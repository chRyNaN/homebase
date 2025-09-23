package codes.chriskeenan.home.server.backend.feature.authentication.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import io.ktor.server.routing.Route
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthApiRoutes @Inject internal constructor(
) : RouteProvider {

    override fun Route.invoke() {
        route("/auth") {

        }
    }
}