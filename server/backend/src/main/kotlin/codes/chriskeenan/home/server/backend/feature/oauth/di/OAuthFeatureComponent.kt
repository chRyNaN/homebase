package codes.chriskeenan.home.server.backend.feature.oauth.di

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.di.component.BackendFeatureComponent
import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.oauth.OAuthFeature
import codes.chriskeenan.home.server.backend.feature.oauth.domain.service.DefaultOAuthService
import codes.chriskeenan.home.server.backend.feature.oauth.domain.service.OAuthService
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.converter.FlowConverterFactory
import de.jensklingenberg.ktorfit.converter.ResponseConverterFactory
import io.ktor.client.HttpClient
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@OAuthFeatureScoped
internal abstract class OAuthFeatureComponent internal constructor(
    @Component internal val applicationDependencies: BackendApplicationDependencies
) : BackendFeatureComponent<OAuthFeature>() {

    abstract override val feature: OAuthFeature

    @Provides
    @OAuthFeatureScoped
    @OAuthKtorFit
    internal fun provideOAuthKtorfit(
        httpClient: HttpClient,
        appConfigLoader: AppConfig.Loader,
    ): Ktorfit =
        Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl(appConfigLoader.load().features.oauth.baseUrl)
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()

    @Provides
    @OAuthFeatureScoped
    internal fun provideOAuthService(service: DefaultOAuthService): OAuthService = service

    internal companion object
}

internal fun OAuthFeatureComponent.Companion.create(
    application: Application
): OAuthFeatureComponent = OAuthFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)