package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserContactDetailsDto public constructor(
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
)