package codes.chriskeenan.home.server.backend.feature.authorization.api

import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.core.api.model.respondApiError
import codes.chriskeenan.home.server.backend.feature.authorization.AuthorizationFeature
import codes.chriskeenan.home.server.backend.feature.authorization.domain.exception.UnauthorizedException
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Decision
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.PermissionQuery
import codes.chriskeenan.home.server.backend.feature.get
import io.ktor.http.HttpStatusCode
import io.ktor.server.routing.RoutingContext
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public suspend fun RoutingContext.authorize(
    query: PermissionQuery,
    onUnauthorized: suspend RoutingContext.(exception: UnauthorizedException?) -> Unit = { exception ->
        // Default: 403 Forbidden with reason if available
        val message = exception?.message ?: "Forbidden"

        call.respondApiError(
            status = HttpStatusCode.Forbidden,
            detail = message
        )
    },
    onAuthorized: suspend RoutingContext.() -> Unit
) {
    authorize(
        queryBuilder = { query },
        onUnauthorized = onUnauthorized,
        onAuthorized = onAuthorized
    )
}

@OptIn(ExperimentalTime::class)
public suspend fun RoutingContext.authorize(
    queryBuilder: RoutingContext.() -> PermissionQuery,
    onUnauthorized: suspend RoutingContext.(exception: UnauthorizedException?) -> Unit = { exception ->
        // Default: 403 Forbidden with reason if available
        val message = exception?.message ?: "Forbidden"

        call.respondApiError(
            status = HttpStatusCode.Forbidden,
            detail = message
        )
    },
    onAuthorized: suspend RoutingContext.() -> Unit
) {
    authorize(
        queryBuilder = queryBuilder,
        onDecision = { decision ->
            if (decision.allowed) {
                onAuthorized()
            } else {
                onUnauthorized(
                    UnauthorizedException(
                        message = decision.reason ?: "Forbidden",
                    )
                )
            }
        }
    )
}

public suspend fun RoutingContext.authorize(
    queryBuilder: RoutingContext.() -> PermissionQuery,
    onDecision: suspend RoutingContext.(decision: Decision) -> Unit,
): Decision {
    val applicationDependencies = this.call.application.applicationDependencies
    val authorizationFeature = applicationDependencies.featureRegistry.get<AuthorizationFeature>()
    val authorizationService = authorizationFeature.authorizationService

    val query = try {
        queryBuilder()
    } catch (e: UnauthorizedException) {
        onDecision(
            Decision(
                allowed = false,
                reason = e.message,
            )
        )

        return Decision(
            allowed = false,
            reason = e.message
        )
    }

    val decision = authorizationService.check(query)

    onDecision(decision)

    return decision
}