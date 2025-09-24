package codes.chriskeenan.home.server.backend.feature.oauth

import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.app.config.feature.OAuthProviderConfig
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.oauth.api.route.WellKnownOpenIdConfigurationRoute
import codes.chriskeenan.home.server.backend.feature.oauth.domain.service.OAuthService
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject
import kotlin.reflect.KClass

internal class OAuthFeature @Inject internal constructor(
    internal val oAuthService: OAuthService,
    private val wellKnownOpenIdConfigurationRoute: WellKnownOpenIdConfigurationRoute,
) : BackendFeature {

    override val name: String = "OAuth"

    override fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        configurationClass == OAuthProviderConfig::class

    override fun Route.installWellKnown() {
        install(wellKnownOpenIdConfigurationRoute)
    }

    override fun Routing.installApi(version: ApiVersion) {
    }

    override fun Routing.installUi() {
    }
}