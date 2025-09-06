package codes.chriskeenan.home.server.backend.feature.auth.api.plugin

import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.auth.HttpAuthHeader
import io.ktor.server.auth.AuthenticationContext
import io.ktor.server.auth.AuthenticationFailedCause
import io.ktor.server.auth.AuthenticationProvider
import io.ktor.server.auth.parseAuthorizationHeader
import io.ktor.server.response.respond

public class HomeBaseAuthPlugin public constructor(
    private val config: HomeBaseAuthConfig = HomeBaseAuthConfig()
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