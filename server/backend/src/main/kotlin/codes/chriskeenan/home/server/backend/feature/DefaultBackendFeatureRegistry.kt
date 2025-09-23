package codes.chriskeenan.home.server.backend.feature

import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Inject

internal class DefaultBackendFeatureRegistry @Inject internal constructor(
    private val featureRegistryProvider: BackendFeature.RegistryProvider,
    private val application: Application
) : BackendFeature.Registry {

    private var cachedFeatures: List<BackendFeature>? = null

    override fun getAll(): List<BackendFeature> {
        cachedFeatures?.let { return it }

        val features = featureRegistryProvider.provide(application)
        cachedFeatures = features

        return features
    }
}