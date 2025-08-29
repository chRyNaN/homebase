package codes.chriskeenan.home.app.server.feature

import codes.chriskeenan.home.app.server.feature.auth.AuthFeatureComponent
import codes.chriskeenan.home.app.server.feature.auth.create
import io.ktor.server.application.Application

internal object DefaultFeatureRegistryProvider : Feature.RegistryProvider {

    override fun provide(application: Application): List<Feature> =
        listOf(
            AuthFeatureComponent.create(application).feature
        )
}