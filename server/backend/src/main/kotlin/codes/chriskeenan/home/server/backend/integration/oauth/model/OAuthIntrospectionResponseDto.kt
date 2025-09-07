package codes.chriskeenan.home.server.backend.integration.oauth.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Minimal RFC 7662 response model; extend with fields your provider returns.
 */
@Serializable
internal data class OAuthIntrospectionResponseDto(
    @SerialName(value = "active") val active: Boolean? = null,
    @SerialName(value = "scope") val scope: String? = null,
    @SerialName(value = "client_id") val clientId: String? = null,
    @SerialName(value = "username") val username: String? = null,
    @SerialName(value = "token_type") val tokenType: String? = null,
    @SerialName(value = "exp") val exp: Long? = null,
    @SerialName(value = "iat") val iat: Long? = null,
    @SerialName(value = "nbf") val nbf: Long? = null,
    @SerialName(value = "sub") val sub: String? = null,
    @SerialName(value = "aud") val aud: String? = null,
    @SerialName(value = "iss") val iss: String? = null,
    @SerialName(value = "jti") val jti: String? = null,
)