package codes.chriskeenan.home.server.backend.feature.authentication.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.core.route.install
import io.ktor.server.routing.Route
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthenticationApiRoutes @Inject internal constructor(
    private val registrationRoutes: AuthenticationRegistrationRoutes,
) : RouteProvider {

    override fun Route.invoke() {
        route("/auth") {
            install(registrationRoutes)
        }
    }
}