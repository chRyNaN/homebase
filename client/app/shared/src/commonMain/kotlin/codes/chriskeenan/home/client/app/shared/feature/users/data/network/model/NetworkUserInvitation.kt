package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlin.time.Instant

@Serializable
public data class NetworkUserInvitation public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
    @SerialName(value = "invited_by") public val invitedByUserId: String,
    @SerialName(value = "roles") public val roles: List<NetworkUserRole> = listOf(NetworkUserRole.MEMBER),
    @SerialName(value = "permissions") public val permissions: List<NetworkUserPermission> = emptyList(),
    @SerialName(value = "membership_type") public val membershipType: NetworkHomeMembershipType? = null,
    @SerialName(value = "status") public val status: NetworkUserInvitationStatus = NetworkUserInvitationStatus.PENDING,
    @SerialName(value = "created_at") public val createdAt: Instant,
    @SerialName(value = "updated_at") public val updatedAt: Instant,
    @SerialName(value = "expires_at") public val expiresAt: Instant? = null,
    @SerialName(value = "decided_at") public val decidedAt: Instant? = null,
    @SerialName(value = "last_sent_at") public val lastSentAt: Instant? = null,
    @SerialName(value = "attempt_count") public val attemptCount: Int = 0,
    @SerialName(value = "message") public val message: String? = null,
)

@Serializable
public enum class NetworkUserInvitationStatus {
    @SerialName("pending")
    PENDING,

    @SerialName("accepted")
    ACCEPTED,

    @SerialName("declined")
    DECLINED,

    @SerialName("cancelled")
    CANCELLED,

    @SerialName("expired")
    EXPIRED
}