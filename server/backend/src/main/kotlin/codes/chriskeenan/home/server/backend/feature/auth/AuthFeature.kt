package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.core.ui.component.respondHtml
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.util.ApiVersion
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import me.tatarka.inject.annotations.Inject

internal class AuthFeature @Inject internal constructor(

) : Feature {

    override val name: String = "Auth"

    override val path: String = "auth"

    override fun Routing.installApi(version: ApiVersion) {

    }

    override fun Routing.installUi() {
        get("/login") {
            call.respondHtml(
                title = "Sign-in"
            ) {

            }
        }
    }
}