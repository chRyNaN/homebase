package codes.chriskeenan.home.server.backend.feature.authentication.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.integration.oauth.OAuthService
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import me.tatarka.inject.annotations.Inject

internal class AuthWellKnownOpenIdConfigurationRoute @Inject internal constructor(
    private val oAuthService: OAuthService
): RouteProvider {

    override fun Route.invoke() {
        get("/.well-known/openid-configuration") {
            val config = oAuthService.getDiscoveryConfiguration()
            call.respond(config)
        }
    }
}