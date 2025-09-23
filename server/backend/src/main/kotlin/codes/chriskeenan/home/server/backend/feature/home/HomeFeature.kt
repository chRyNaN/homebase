package codes.chriskeenan.home.server.backend.feature.home

import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.home.api.route.HomeBaseHomeInfoRoute
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject
import kotlin.reflect.KClass

internal class HomeFeature @Inject internal constructor(
    private val homeInfoRoute: HomeBaseHomeInfoRoute
) : BackendFeature {

    override val name: String = "Home"

    override val baseApiPath: String = "home"

    override fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        false // TODO

    override fun Routing.installApi(version: ApiVersion) {
        route("/home") {
            install(homeInfoRoute)
        }
    }

    override fun Routing.installUi() {
    }
}