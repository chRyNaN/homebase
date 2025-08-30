package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.feature.auth.AuthFeatureComponent
import codes.chriskeenan.home.server.backend.feature.auth.create
import io.ktor.server.application.Application

internal object DefaultFeatureRegistryProvider : Feature.RegistryProvider {

    override fun provide(application: Application): List<Feature> =
        listOf(
            AuthFeatureComponent.create(application).feature
        )
}