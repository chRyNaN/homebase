package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.feature.auth.api.route.AuthApiRoutes
import codes.chriskeenan.home.server.backend.feature.auth.api.route.AuthWellKnownOpenIdConfigurationRoute
import codes.chriskeenan.home.server.backend.feature.auth.ui.route.AuthUIRoutes
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

internal class AuthFeature @Inject internal constructor(
    private val apiRoutes: AuthApiRoutes,
    private val authWellKnownOpenIdConfigurationRoute: AuthWellKnownOpenIdConfigurationRoute,
    private val authUIRoutes: AuthUIRoutes,
) : Feature {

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