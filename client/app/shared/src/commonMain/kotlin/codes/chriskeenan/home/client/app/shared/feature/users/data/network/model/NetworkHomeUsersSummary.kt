package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkHomeUsersSummary public constructor(
    @SerialName(value = "total_users") public val totalUsers: Int,
    @SerialName(value = "active_members") public val activeMembers: Int,
    @SerialName(value = "temporary_users") public val temporaryUsers: Int,
    @SerialName(value = "admins") public val admins: Int,
    @SerialName(value = "pending_requests") public val pendingRequests: Int,
    @SerialName(value = "present_now") public val presentNow: Int,
    @SerialName(value = "home_user_ids") public val homeUserIds: List<String> = emptyList()
)