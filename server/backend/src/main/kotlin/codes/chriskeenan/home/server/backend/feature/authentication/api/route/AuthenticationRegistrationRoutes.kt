package codes.chriskeenan.home.server.backend.feature.authentication.api.route

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.feature.authentication.api.model.UserRegistrationChallengeRequestBodyDto
import io.ktor.server.request.receive
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthenticationRegistrationRoutes @Inject internal constructor(
    private val appConfigLoader: AppConfig.Loader,
) : RouteProvider {

    override fun Route.invoke() {
        route("/registration") {
            post("/challenge") {
                val requestBody = this.call.receive<UserRegistrationChallengeRequestBodyDto>()

                appConfigLoader.load().features.authentication.supportedIdentifiers

                // TODO: Handle request
            }

            post("/verification") {
                // TODO: Handle request
            }
        }
    }
}