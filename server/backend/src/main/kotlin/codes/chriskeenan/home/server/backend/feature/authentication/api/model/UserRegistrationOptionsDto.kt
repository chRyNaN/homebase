package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserRegistrationOptionsDto public constructor(
    @SerialName(value = "username") public val username: String,
    @SerialName(value = "display_name") public val displayName: String? = null,
)