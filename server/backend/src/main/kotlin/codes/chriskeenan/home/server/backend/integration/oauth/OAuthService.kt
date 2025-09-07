package codes.chriskeenan.home.server.backend.integration.oauth

import codes.chriskeenan.home.server.backend.integration.oauth.model.OAuthIntrospectedToken
import kotlinx.serialization.json.JsonElement

public interface OAuthService {

    public suspend fun introspectToken(token: String): OAuthIntrospectedToken

    public suspend fun getDiscoveryConfiguration(): JsonElement
}