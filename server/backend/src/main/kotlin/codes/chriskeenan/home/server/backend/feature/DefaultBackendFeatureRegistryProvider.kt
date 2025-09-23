package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.feature.authentication.AuthenticationFeatureComponent
import codes.chriskeenan.home.server.backend.feature.authentication.create
import codes.chriskeenan.home.server.backend.feature.authorization.AuthorizationFeatureComponent
import codes.chriskeenan.home.server.backend.feature.authorization.create
import codes.chriskeenan.home.server.backend.feature.home.HomeFeatureComponent
import codes.chriskeenan.home.server.backend.feature.home.create
import codes.chriskeenan.home.server.backend.feature.users.UsersFeatureComponent
import codes.chriskeenan.home.server.backend.feature.users.create
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Inject

internal class DefaultBackendFeatureRegistryProvider @Inject internal constructor() : BackendFeature.RegistryProvider {

    override fun provide(
        application: Application
    ): List<BackendFeature> {
        val authorizationFeatureComponent = AuthorizationFeatureComponent.create(application)

        return listOf(
            authorizationFeatureComponent.feature,
            AuthenticationFeatureComponent.create(application).feature,
            HomeFeatureComponent.create(application).feature,
            UsersFeatureComponent.create(
                application = application,
                authorizationFeatureComponent = authorizationFeatureComponent
            ).feature,
        )
    }
}