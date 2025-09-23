package codes.chriskeenan.home.server.backend.app.plugin

import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.core.api.route.apiRoutes
import codes.chriskeenan.home.server.backend.core.api.route.uiRoutes
import io.ktor.server.application.ApplicationPlugin
import io.ktor.server.application.createApplicationPlugin
import io.ktor.server.routing.routing

public val Features: ApplicationPlugin<FeaturePluginConfig> =
    createApplicationPlugin("Features", ::FeaturePluginConfig) {
        val provider = pluginConfig.registryProvider ?: (application.applicationDependencies.featureRegistryProvider)
        val features = provider.provide(application)

        application.routing {
            features.forEach { feature ->
                feature.apply {
                    installRoot()
                }
            }

            apiRoutes(features)
            uiRoutes(features)
        }
    }

public class FeaturePluginConfig {
    public var registryProvider: BackendFeature.RegistryProvider? = null
}