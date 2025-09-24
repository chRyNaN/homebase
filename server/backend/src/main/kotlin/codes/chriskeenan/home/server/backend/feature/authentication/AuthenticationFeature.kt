package codes.chriskeenan.home.server.backend.feature.authentication

import codes.chriskeenan.home.server.backend.app.config.feature.AuthenticationFeatureConfig
import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.authentication.api.route.AuthenticationApiRoutes
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.feature.authentication.ui.route.AuthenticationUIRoutes
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject
import kotlin.reflect.KClass

internal class AuthenticationFeature @Inject internal constructor(
    private val apiRoutes: AuthenticationApiRoutes,
    private val authUIRoutes: AuthenticationUIRoutes,
) : BackendFeature {

    override val name: String = "Auth"

    override fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        configurationClass == AuthenticationFeatureConfig::class

    override fun Route.installWellKnown() {
    }

    override fun Routing.installApi(version: ApiVersion) {
        install(apiRoutes)
    }

    override fun Routing.installUi() {
        install(authUIRoutes)
    }
}