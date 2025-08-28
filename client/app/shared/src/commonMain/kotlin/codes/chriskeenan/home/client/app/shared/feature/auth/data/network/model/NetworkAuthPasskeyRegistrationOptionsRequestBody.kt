package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model

import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeMembershipType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkAuthPasskeyRegistrationOptionsRequestBody public constructor(
    @SerialName(value = "email") public val email: String,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
    @SerialName(value = "username") public val username: String? = null,
    @SerialName(value = "display_name") public val displayName: String? = null,
    @SerialName(value = "membership_type") public val membershipType: NetworkHomeMembershipType = NetworkHomeMembershipType.MEMBER,
    @SerialName(value = "reason") public val reason: String? = null,
)