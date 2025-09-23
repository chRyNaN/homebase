package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.feature.BackendFeature.Registry
import io.ktor.server.application.Application
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import kotlin.reflect.KClass

public interface BackendFeature {

    public val name: String

    public val description: String? get() = null

    public val baseApiPath: String get() = ""

    public fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        false

    public fun Routing.installRoot() {}

    public fun Routing.installApi(version: ApiVersion) {}

    public fun Routing.installUi() {}

    public fun Route.installWellKnown() {}

    public interface Registry {

        public fun getAll(): List<BackendFeature>

        @Suppress("UNCHECKED_CAST")
        public fun <Feature : BackendFeature> get(
            kClass: KClass<Feature>
        ): Feature = getAll().first {
            kClass.isInstance(it)
        } as Feature

        public companion object
    }

    public fun interface RegistryProvider {

        public fun provide(application: Application): List<BackendFeature>

        public companion object
    }

    public companion object
}

public inline fun <reified Feature : BackendFeature> Registry.get(): Feature =
    get(kClass = Feature::class)