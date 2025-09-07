package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.core.api.route.install
import codes.chriskeenan.home.server.backend.core.ui.component.respondHtml
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.feature.auth.api.route.AuthApiRoutes
import codes.chriskeenan.home.server.backend.feature.auth.api.route.AuthWellKnownOpenIdConfigurationRoute
import codes.chriskeenan.home.server.backend.util.ApiVersion
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthFeature @Inject internal constructor(
    private val apiRoutes: AuthApiRoutes,
    private val authWellKnownOpenIdConfigurationRoute: AuthWellKnownOpenIdConfigurationRoute,
) : Feature {

    override val name: String = "Auth"

    override fun Route.installWellKnown() {
        install(authWellKnownOpenIdConfigurationRoute)
    }

    override fun Routing.installApi(version: ApiVersion) {
        route("/auth") {
            install(apiRoutes)
        }
    }

    override fun Routing.installUi() {
        route("/auth") {

        }

        get("/login") {
            call.respondHtml(
                title = "Sign-in"
            ) {

            }
        }
    }
}