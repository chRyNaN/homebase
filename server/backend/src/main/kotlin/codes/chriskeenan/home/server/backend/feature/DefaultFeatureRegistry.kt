package codes.chriskeenan.home.server.backend.feature

import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Inject

internal class DefaultFeatureRegistry @Inject internal constructor(
    private val featureRegistryProvider: Feature.RegistryProvider,
    private val application: Application
) : Feature.Registry {

    private var cachedFeatures: List<Feature>? = null

    override fun get(): List<Feature> {
        cachedFeatures?.let { return it }

        val features = featureRegistryProvider.provide(application)
        cachedFeatures = features

        return features
    }
}