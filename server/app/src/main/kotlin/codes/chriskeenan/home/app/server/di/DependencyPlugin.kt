package codes.chriskeenan.home.app.server.di

import io.ktor.server.application.*
import io.ktor.server.application.hooks.*
import io.ktor.util.*
import kotlinx.coroutines.CoroutineScope

internal fun Application.installDependencies(coroutineScope: CoroutineScope): ApplicationDependencies {
    val applicationComponent = ApplicationDependencies.create(
        application = this,
        coroutineScope = coroutineScope
    )

    dependenciesSingleton = applicationComponent

    install(DependencyPlugin) {
        this.applicationComponent = applicationComponent
    }

    return applicationComponent
}

@Suppress("UnusedReceiverParameter")
internal fun Application.dependencies(): ApplicationDependencies = dependenciesSingleton

internal fun ApplicationCall.applicationDependencies(): ApplicationDependencies =
    this.attributes[applicationComponentAttributeKey]

internal fun ApplicationEnvironment.applicationDependencies(): ApplicationDependencies =
    dependenciesSingleton

private class DependencyPluginConfig {

    lateinit var applicationComponent: ApplicationComponent
}

private val DependencyPlugin = createApplicationPlugin(
    name = "dependencyPlugin",
    createConfiguration = ::DependencyPluginConfig
) {
    on(CallSetup) { call ->
        call.attributes.put(applicationComponentAttributeKey, pluginConfig.applicationComponent)
    }
}

private val applicationComponentAttributeKey =
    AttributeKey<ApplicationComponent>("ApplicationComponentAttributeKey")

private lateinit var dependenciesSingleton: ApplicationDependencies