package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserAccessRequest public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
    @SerialName(value = "requested_username") public val requestedUsername: String? = null,
    @SerialName(value = "requested_display_name") public val requestedDisplayName: String? = null,
    @SerialName(value = "requested_membership_type") public val requestedMembershipType: NetworkHomeMembershipType = NetworkHomeMembershipType.MEMBER,
    @SerialName(value = "status") public val status: NetworkUserAccessRequestStatus = NetworkUserAccessRequestStatus.PENDING,
    @SerialName(value = "reason") public val reason: String? = null,
    @SerialName(value = "created_at") public val createdAt: Instant? = null,
    @SerialName(value = "decided_at") public val decidedAt: Instant? = null,
    @SerialName(value = "decided_by_user_id") public val decidedByUserId: String? = null,
    @SerialName(value = "decision_note") public val decisionNote: String? = null,
)

@Serializable
public enum class NetworkUserAccessRequestStatus {
    @SerialName("pending")
    PENDING,

    @SerialName("approved")
    APPROVED,

    @SerialName("denied")
    DENIED,

    @SerialName("cancelled")
    CANCELLED,

    @SerialName("expired")
    EXPIRED,
}