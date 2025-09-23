package codes.chriskeenan.home.server.backend.feature.authentication.ui.route

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.core.ui.component.respondFrontendAppHtmlPage
import io.ktor.http.URLBuilder
import io.ktor.server.response.respondRedirect
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthenticationUIRoutes @Inject internal constructor(
    private val appConfigLoader: AppConfig.Loader,
) : RouteProvider {

    override fun Route.invoke() {
        route("/auth") {
            // Redirect to the OAuth flow. This is provided for convenience.
            get {
                val oauthUrl = appConfigLoader.load().features.oauth.authUrl

                call.respondRedirect(
                    url = oauthUrl,
                    permanent = false
                )
            }

            get("/signin") {
                val oauthUrl = appConfigLoader.load().features.oauth.authUrl

                // FIXME: It looks like it might not preserve my custom parameters.
                val redirectUrl = URLBuilder(oauthUrl).apply {
                    parameters.append(name = "authMode", value = "signin")
                }.buildString()

                call.respondRedirect(
                    url = redirectUrl,
                    permanent = false
                )
            }

            get("/signup") {
                val oauthUrl = appConfigLoader.load().features.oauth.authUrl

                // FIXME: It looks like it might not preserve my custom parameters.
                val redirectUrl = URLBuilder(oauthUrl).apply {
                    parameters.append(name = "authMode", value = "signup")
                }.buildString()

                call.respondRedirect(
                    url = redirectUrl,
                    permanent = false
                )
            }

            get("/login") {
                call.respondFrontendAppHtmlPage()
            }

            get("/verify") {
                call.respondFrontendAppHtmlPage()
            }

            get("/consent") {
                call.respondFrontendAppHtmlPage()
            }

            get("/logout") {
                call.respondFrontendAppHtmlPage()
            }
        }
    }
}