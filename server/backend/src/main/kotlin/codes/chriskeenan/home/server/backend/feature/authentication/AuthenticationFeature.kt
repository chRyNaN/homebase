package codes.chriskeenan.home.server.backend.feature.authentication

import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.authentication.api.route.AuthApiRoutes
import codes.chriskeenan.home.server.backend.feature.authentication.api.route.AuthWellKnownOpenIdConfigurationRoute
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.feature.authentication.ui.route.AuthenticationUIRoutes
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

internal class AuthenticationFeature @Inject internal constructor(
    private val apiRoutes: AuthApiRoutes,
    private val authWellKnownOpenIdConfigurationRoute: AuthWellKnownOpenIdConfigurationRoute,
    private val authUIRoutes: AuthenticationUIRoutes,
) : BackendFeature {

    override val name: String = "Auth"

    override fun Route.installWellKnown() {
        install(authWellKnownOpenIdConfigurationRoute)
    }

    override fun Routing.installApi(version: ApiVersion) {
        install(apiRoutes)
    }

    override fun Routing.installUi() {
        install(authUIRoutes)
    }
}