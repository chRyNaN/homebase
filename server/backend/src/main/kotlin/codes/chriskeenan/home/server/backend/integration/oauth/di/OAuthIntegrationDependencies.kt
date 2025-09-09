package codes.chriskeenan.home.server.backend.integration.oauth.di

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.di.scope.ApplicationScoped
import codes.chriskeenan.home.server.backend.app.di.qualifier.OAuthKtorFit
import codes.chriskeenan.home.server.backend.integration.oauth.DefaultOAuthService
import codes.chriskeenan.home.server.backend.integration.oauth.OAuthService
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.converter.FlowConverterFactory
import de.jensklingenberg.ktorfit.converter.ResponseConverterFactory
import io.ktor.client.HttpClient
import me.tatarka.inject.annotations.Provides

public interface OAuthIntegrationDependencies {

    @Provides
    @ApplicationScoped
    @OAuthKtorFit
    public fun provideOAuthKtorfit(
        httpClient: HttpClient,
        appConfigLoader: AppConfig.Loader,
    ): Ktorfit =
        Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl(appConfigLoader.load().oauthProvider.baseUrl)
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()

    @Provides
    @ApplicationScoped
    public fun provideOAuthService(service: DefaultOAuthService): OAuthService = service
}