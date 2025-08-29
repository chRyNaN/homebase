package codes.chriskeenan.home.app.server.feature.auth

import codes.chriskeenan.home.app.server.feature.Feature
import codes.chriskeenan.home.app.server.util.ApiVersion
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

internal class AuthFeature @Inject internal constructor(

) : Feature {

    override val name: String = "Auth"

    override val path: String = "auth"

    override fun Routing.installApi(version: ApiVersion) {

    }

    override fun Routing.installUi() {

    }
}