package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.core.ui.component.respondHtml
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.util.ApiVersion
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class AuthFeature @Inject internal constructor(

) : Feature {

    override val name: String = "Auth"

    override val baseApiPath: String = "auth"

    override fun Routing.installApi(version: ApiVersion) {
        route("/auth") {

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