package codes.chriskeenan.home.server.backend.app.plugin

import codes.chriskeenan.home.server.backend.app.di.component.BackendApplicationComponent
import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.create
import codes.chriskeenan.home.server.backend.core.api.route.apiRoutes
import codes.chriskeenan.home.server.backend.core.api.route.uiRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.routing
import io.ktor.util.AttributeKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

private val AppComponentAttr = AttributeKey<BackendApplicationDependencies>("app.dependencies")

public val ApplicationDependencyInjection: ApplicationPlugin<ApplicationDependencyInjectionConfig> =
    createApplicationPlugin("ApplicationDependencyInjection", ::ApplicationDependencyInjectionConfig) {
        val dependencies = BackendApplicationComponent.create(
            application = application,
            coroutineScope = pluginConfig.coroutineScope,
        )

        application.attributes.put(AppComponentAttr, dependencies)

        val featureProvider = application.applicationDependencies.featureRegistryProvider
        val features = featureProvider.provide(application)

        application.routing {
            features.forEach { feature ->
                feature.apply {
                    installRoot()
                }
            }

            apiRoutes(features)
            uiRoutes(features)
        }

        application.monitor.subscribe(ApplicationStopped) {
            dependencies.close()

            features.forEach { feature ->
                // TODO: feature.close()
            }
        }
    }

public class ApplicationDependencyInjectionConfig {

    public var coroutineScope: CoroutineScope = MainScope()
}

// Convenient accessors
internal val Application.applicationDependencies: BackendApplicationDependencies
    get() = attributes[AppComponentAttr]

internal val ApplicationCall.applicationDependencies: BackendApplicationDependencies
    get() = application.attributes[AppComponentAttr]