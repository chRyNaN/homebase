package codes.chriskeenan.home.server.backend.feature.auth.domain.usecase

import codes.chriskeenan.home.server.backend.feature.auth.data.model.IntrospectedToken
import codes.chriskeenan.home.server.backend.integration.oauth.service.OAuthNetworkService
import me.tatarka.inject.annotations.Inject

internal class IntrospectTokenUseCase @Inject internal constructor(
    private val oAuthNetworkService: OAuthNetworkService,
) {

    suspend operator fun invoke(token: String): IntrospectedToken {
        require(token.isNotBlank()) { "Token cannot be blank" }

        TODO()
    }
}