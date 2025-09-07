package codes.chriskeenan.home.server.backend.integration.oauth.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class OAuthIntrospectionRequestDto(
    @SerialName(value = "token") val token: String,
    @SerialName(value = "token_type_hint") val tokenTypeHint: String? = null,
    @SerialName(value = "client_id") val clientId: String? = null,
    @SerialName(value = "client_secret") val clientSecret: String? = null,
)