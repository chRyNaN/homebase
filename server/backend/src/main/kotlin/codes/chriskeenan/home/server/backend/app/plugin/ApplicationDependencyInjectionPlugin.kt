package codes.chriskeenan.home.server.backend.app.plugin

import codes.chriskeenan.home.server.backend.app.di.ApplicationDependencies
import io.ktor.server.application.*
import io.ktor.util.AttributeKey

private val AppComponentAttr = AttributeKey<ApplicationDependencies>("app.dependencies")

public val ApplicationDependencyInjection: ApplicationPlugin<ApplicationDependencyInjectionConfig> =
    createApplicationPlugin("ApplicationDependencyInjection", ::ApplicationDependencyInjectionConfig) {
        val dependencies = pluginConfig.factory.create(application)

        application.attributes.put(AppComponentAttr, dependencies)

        application.monitor.subscribe(ApplicationStopped) {
            dependencies.close()
        }
    }

public class ApplicationDependencyInjectionConfig {
    public lateinit var factory: ApplicationDependencies.Factory
}

// Convenient accessors
public val Application.applicationDependencies: ApplicationDependencies
    get() = attributes[AppComponentAttr]

public val ApplicationCall.applicationDependencies: ApplicationDependencies
    get() = application.attributes[AppComponentAttr]