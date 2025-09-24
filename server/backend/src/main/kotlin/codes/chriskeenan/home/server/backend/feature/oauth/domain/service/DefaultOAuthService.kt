package codes.chriskeenan.home.server.backend.feature.oauth.domain.service

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.feature.oauth.di.OAuthKtorFit
import codes.chriskeenan.home.server.backend.feature.oauth.api.mapper.toOAuthIntrospectedToken
import codes.chriskeenan.home.server.backend.feature.oauth.api.model.OAuthIntrospectionRequestDto
import codes.chriskeenan.home.server.backend.feature.oauth.data.service.OAuthNetworkService
import codes.chriskeenan.home.server.backend.feature.oauth.domain.model.OAuthIntrospectedToken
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