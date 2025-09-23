package codes.chriskeenan.home.server.backend.feature.home

import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.home.api.route.HomeBaseHomeInfoRoute
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class HomeFeature @Inject internal constructor(
    private val homeInfoRoute: HomeBaseHomeInfoRoute
) : BackendFeature {

    override val name: String = "Home"

    override val baseApiPath: String = "home"

    override fun Routing.installApi(version: ApiVersion) {
        route("/home") {
            install(homeInfoRoute)
        }
    }

    override fun Routing.installUi() {
    }
}