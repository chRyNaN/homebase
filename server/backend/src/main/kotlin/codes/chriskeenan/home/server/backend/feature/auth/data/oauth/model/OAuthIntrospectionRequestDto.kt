package codes.chriskeenan.home.server.backend.feature.auth.data.oauth.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class OAuthIntrospectionRequestDto public constructor(
    @SerialName(value = "token") public val token: String,
    @SerialName(value = "token_type_hint") public val tokenTypeHint: String? = null,
    @SerialName(value = "client_id") public val clientId: String? = null,
    @SerialName(value = "client_secret") public val clientSecret: String? = null,
)