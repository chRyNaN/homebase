package codes.chriskeenan.home.server.backend.app.plugin

import codes.chriskeenan.home.server.backend.app.di.component.ApplicationComponent
import codes.chriskeenan.home.server.backend.app.di.dependency.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.create
import io.ktor.server.application.*
import io.ktor.util.AttributeKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

private val AppComponentAttr = AttributeKey<ApplicationDependencies>("app.dependencies")

public val ApplicationDependencyInjection: ApplicationPlugin<ApplicationDependencyInjectionConfig> =
    createApplicationPlugin("ApplicationDependencyInjection", ::ApplicationDependencyInjectionConfig) {
        val dependencies = ApplicationComponent.create(
            application = application,
            coroutineScope = pluginConfig.coroutineScope,
        )

        application.attributes.put(AppComponentAttr, dependencies)

        application.monitor.subscribe(ApplicationStopped) {
            dependencies.close()
        }
    }

public class ApplicationDependencyInjectionConfig {

    public var coroutineScope: CoroutineScope = MainScope()
}

// Convenient accessors
public val Application.applicationDependencies: ApplicationDependencies
    get() = attributes[AppComponentAttr]

public val ApplicationCall.applicationDependencies: ApplicationDependencies
    get() = application.attributes[AppComponentAttr]