package codes.chriskeenan.home.app.server.plugin

import codes.chriskeenan.home.app.server.feature.Feature
import codes.chriskeenan.home.app.server.route.apiRoutes
import codes.chriskeenan.home.app.server.route.uiRoutes
import io.ktor.server.application.ApplicationPlugin
import io.ktor.server.application.createApplicationPlugin
import io.ktor.server.routing.routing

public val Features: ApplicationPlugin<FeaturePluginConfig> =
    createApplicationPlugin("Features", ::FeaturePluginConfig) {
        val features = pluginConfig.registryProvider.provide(application)

        application.routing {
            apiRoutes(features)
            uiRoutes(features)
        }
    }

public class FeaturePluginConfig {
    public lateinit var registryProvider: Feature.RegistryProvider
}