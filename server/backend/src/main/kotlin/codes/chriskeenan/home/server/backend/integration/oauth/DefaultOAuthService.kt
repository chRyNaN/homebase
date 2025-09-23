package codes.chriskeenan.home.server.backend.integration.oauth

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.di.qualifier.OAuthKtorFit
import codes.chriskeenan.home.server.backend.integration.oauth.mapper.toOAuthIntrospectedToken
import codes.chriskeenan.home.server.backend.integration.oauth.model.OAuthIntrospectedToken
import codes.chriskeenan.home.server.backend.integration.oauth.model.OAuthIntrospectionRequestDto
import codes.chriskeenan.home.server.backend.integration.oauth.service.OAuthNetworkService
import de.jensklingenberg.ktorfit.Ktorfit
import kotlinx.serialization.json.JsonElement
import me.tatarka.inject.annotations.Inject

public class DefaultOAuthService @Inject public constructor(
    private val appConfigLoader: AppConfig.Loader,
    @OAuthKtorFit private val ktorfit: Ktorfit,
) : OAuthService {

    // TODO: Use DI when we can work it correctly with internal scoped dependencies
    private val networkService: OAuthNetworkService = ktorfit.create()

    override suspend fun introspectToken(token: String): OAuthIntrospectedToken =
        networkService.introspectToken(
            url = appConfigLoader.load().features.oauth.introspectionUrl,
            body = OAuthIntrospectionRequestDto(token = token)
        ).toOAuthIntrospectedToken(token = token)

    override suspend fun getDiscoveryConfiguration(): JsonElement =
        networkService.getDiscoveryConfiguration()
}