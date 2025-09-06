package codes.chriskeenan.home.server.backend.feature.auth.data.oauth.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Minimal RFC 7662 response model; extend with fields your provider returns.
 */
@Serializable
public data class OAuthIntrospectionResponseDto public constructor(
    @SerialName(value = "active") public val active: Boolean? = null,
    @SerialName(value = "scope") public val scope: String? = null,
    @SerialName(value = "client_id") public val clientId: String? = null,
    @SerialName(value = "username") public val username: String? = null,
    @SerialName(value = "token_type") public val tokenType: String? = null,
    @SerialName(value = "exp") public val exp: Long? = null,
    @SerialName(value = "iat") public val iat: Long? = null,
    @SerialName(value = "nbf") public val nbf: Long? = null,
    @SerialName(value = "sub") public val sub: String? = null,
    @SerialName(value = "aud") public val aud: String? = null,
    @SerialName(value = "iss") public val iss: String? = null,
    @SerialName(value = "jti") public val jti: String? = null,
)