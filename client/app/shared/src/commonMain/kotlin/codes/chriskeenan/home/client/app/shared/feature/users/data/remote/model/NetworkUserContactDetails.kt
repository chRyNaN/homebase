package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserContactDetails public constructor(
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
)