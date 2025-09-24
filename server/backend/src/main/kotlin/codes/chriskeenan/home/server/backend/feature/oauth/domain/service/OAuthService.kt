package codes.chriskeenan.home.server.backend.feature.oauth.domain.service

import codes.chriskeenan.home.server.backend.feature.oauth.domain.model.OAuthIntrospectedToken
import kotlinx.serialization.json.JsonElement

public interface OAuthService {

    public suspend fun introspectToken(token: String): OAuthIntrospectedToken

    public suspend fun getDiscoveryConfiguration(): JsonElement
}