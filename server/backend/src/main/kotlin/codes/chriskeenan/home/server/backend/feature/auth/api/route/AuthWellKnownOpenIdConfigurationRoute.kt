package codes.chriskeenan.home.server.backend.feature.auth.api.route

import codes.chriskeenan.home.server.backend.core.api.route.RouteProvider
import codes.chriskeenan.home.server.backend.integration.oauth.OAuthService
import io.ktor.server.routing.Route
import me.tatarka.inject.annotations.Inject

internal class AuthWellKnownOpenIdConfigurationRoute @Inject internal constructor(
    private val oAuthService: OAuthService
): RouteProvider {

    override fun Route.invoke() {

    }
}
