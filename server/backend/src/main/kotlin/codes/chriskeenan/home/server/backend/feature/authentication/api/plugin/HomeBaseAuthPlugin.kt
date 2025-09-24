package codes.chriskeenan.home.server.backend.feature.authentication.api.plugin

import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.get
import codes.chriskeenan.home.server.backend.feature.oauth.OAuthFeature
import codes.chriskeenan.home.server.backend.feature.oauth.domain.service.OAuthService
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.auth.HttpAuthHeader
import io.ktor.server.application.Application
import io.ktor.server.auth.AuthenticationConfig
import io.ktor.server.auth.AuthenticationContext
import io.ktor.server.auth.AuthenticationFailedCause
import io.ktor.server.auth.AuthenticationProvider
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.parseAuthorizationHeader
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public class HomeBaseAuthPlugin public constructor(
    config: HomeBaseAuthConfig = HomeBaseAuthConfig(),
    private val oAuthService: OAuthService,
    private val clock: Clock = Clock.System,
) : AuthenticationProvider(
    config = config,
) {

    override suspend fun onAuthenticate(context: AuthenticationContext) {
        if (skipWhen.any { skip -> skip(context.call) }) {
            // Skips adding principal; other providers may still run.
            return
        }

        val token = context.call.request.parseAuthorizationHeader()
            ?.let { authHeader -> authHeader as? HttpAuthHeader.Single }
            ?.takeIf { authHeader -> authHeader.authScheme == "Bearer" }
            ?.blob
            ?.takeIf { blob -> blob.isNotBlank() }

        if (token.isNullOrBlank()) {
            return context.challengeUnauthorized(
                cause = AuthenticationFailedCause.NoCredentials,
            )
        }

        val introspectedToken = try {
            oAuthService.introspectToken(token = token)
        } catch (e: Exception) {
            return context.challengeUnauthorized(
                cause = AuthenticationFailedCause.Error(message = e.message ?: "Unknown error"),
            )
        }

        if (!introspectedToken.active) {
            return context.challengeUnauthorized(
                cause = AuthenticationFailedCause.InvalidCredentials,
            )
        }

        if (introspectedToken.expiresAt != null && introspectedToken.expiresAt < clock.now()) {
            return context.challengeUnauthorized(
                cause = AuthenticationFailedCause.InvalidCredentials,
            )
        }

        val principal = HomeBasePrincipal(
            token = introspectedToken.token,
            userId = introspectedToken.userId,
            expiresAt = introspectedToken.expiresAt,
            scopes = introspectedToken.scopes,
        )

        context.principal("homebase", principal)
    }

    private fun AuthenticationContext.challengeUnauthorized(
        cause: AuthenticationFailedCause,
        realm: String = "homebase"
    ) {
        this.challenge(name ?: "homebase-auth", cause) { challenge, call ->
            // RFC 6750 recommends a WWW-Authenticate header for Bearer challenges.
            call.response.headers.append(
                HttpHeaders.WWWAuthenticate,
                "Bearer realm=\"$realm\""
            )
            call.respond(HttpStatusCode.Unauthorized)
            challenge.complete()
        }
    }
}

public class HomeBaseAuthConfig : AuthenticationProvider.Config(name = "homebase-auth")

@OptIn(ExperimentalTime::class)
public data class HomeBasePrincipal public constructor(
    public val token: String,
    public val userId: String? = null,
    public val expiresAt: Instant? = null,
    public val scopes: List<String> = emptyList(),
)

@OptIn(ExperimentalTime::class)
public fun AuthenticationConfig.homeBase(
    application: Application,
    configure: HomeBaseAuthConfig.() -> Unit = {}
) {
    val config = HomeBaseAuthConfig().apply(configure)
    val applicationDependencies = application.applicationDependencies
    val featureRegistry = applicationDependencies.featureRegistry
    val oAuthFeature = featureRegistry.get<OAuthFeature>()
    val oAuthService = oAuthFeature.oAuthService
    val clock = applicationDependencies.clock
    val provider = HomeBaseAuthPlugin(
        config = config,
        oAuthService = oAuthService,
        clock = clock
    )

    register(provider)
}

public fun Route.requireHomeBaseAuth(
    optional: Boolean = false,
    build: Route.() -> Unit
) {
    authenticate(
        "homebase-auth",
        optional = optional,
        build = build,
    )
}