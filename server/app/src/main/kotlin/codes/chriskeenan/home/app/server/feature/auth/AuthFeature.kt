package codes.chriskeenan.home.app.server.feature.auth

import codes.chriskeenan.home.app.server.core.ui.respondHtml
import codes.chriskeenan.home.app.server.feature.Feature
import codes.chriskeenan.home.app.server.feature.auth.ui.signInForm
import codes.chriskeenan.home.app.server.util.ApiVersion
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.route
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
                signInForm(
                    identifierValue = "sign-in",
                    onUsePasskeyAction = "action",
                    onSendCodeAction = "action",
                    title = "Sign-in"
                )
            }
        }
    }
}