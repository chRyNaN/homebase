package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.feature.authentication.di.AuthenticationFeatureComponent
import codes.chriskeenan.home.server.backend.feature.authentication.di.create
import codes.chriskeenan.home.server.backend.feature.authorization.di.AuthorizationFeatureComponent
import codes.chriskeenan.home.server.backend.feature.authorization.di.create
import codes.chriskeenan.home.server.backend.feature.home.di.HomeFeatureComponent
import codes.chriskeenan.home.server.backend.feature.home.di.create
import codes.chriskeenan.home.server.backend.feature.oauth.di.OAuthFeatureComponent
import codes.chriskeenan.home.server.backend.feature.oauth.di.create
import codes.chriskeenan.home.server.backend.feature.users.di.UsersFeatureComponent
import codes.chriskeenan.home.server.backend.feature.users.di.create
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
            OAuthFeatureComponent.create(application).feature,
            HomeFeatureComponent.create(application).feature,
            UsersFeatureComponent.create(
                application = application,
                authorizationFeatureComponent = authorizationFeatureComponent
            ).feature,
        )
    }
}