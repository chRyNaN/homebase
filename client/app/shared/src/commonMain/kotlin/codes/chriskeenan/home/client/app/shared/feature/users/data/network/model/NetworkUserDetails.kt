package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserDetails public constructor(
    @SerialName(value = "user") public val user: NetworkUser,
    @SerialName(value = "profile") public val profile: NetworkUserProfile,
    @SerialName(value = "status") public val status: NetworkUserStatus? = null,
    @SerialName(value = "important_events") public val importantEvents: List<NetworkUserImportantEvent> = emptyList(),
)