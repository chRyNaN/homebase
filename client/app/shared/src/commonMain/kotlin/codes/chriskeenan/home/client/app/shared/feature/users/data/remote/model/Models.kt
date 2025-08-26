package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Users domain for the Smart Home application.
 * - Supports roles and fine-grained permissions.
 * - Models temporary memberships and access requests.
 * - Captures presence and optional social/family relationships among users.
 */


// ---- Access Requests ----

@Serializable
public enum class AccessRequestStatus {
    @SerialName("pending")
    PENDING,

    @SerialName("approved")
    APPROVED,

    @SerialName("denied")
    DENIED
}

@Serializable
public data class AccessRequest(
    @SerialName("id") val id: String,
    @SerialName("requester_user_id") val requesterUserId: String? = null, // may be null for external requests
    @SerialName("requested_username") val requestedUsername: String? = null,
    @SerialName("requested_display_name") val requestedDisplayName: String? = null,
    @SerialName("requested_membership_type") val requestedMembershipType: NetworkHomeMembershipType = NetworkHomeMembershipType.REQUESTER,

    @SerialName("status") val status: AccessRequestStatus = AccessRequestStatus.PENDING,
    @SerialName("reason") val reason: String? = null,

    @SerialName("created") val created: Instant? = null,
    @SerialName("decided_by_user_id") val decidedByUserId: String? = null,
    @SerialName("decided_at") val decidedAt: Instant? = null,
    @SerialName("decision_note") val decisionNote: String? = null
)

// ---- Request DTOs ----

@Serializable
public data class CreateUserRequest(
    @SerialName("username") val username: String,
    @SerialName("display_name") val displayName: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    @SerialName("roles") val roles: List<NetworkUserRole> = listOf(NetworkUserRole.MEMBER),
    @SerialName("permissions") val permissions: List<NetworkUserPermission> = emptyList(),
    @SerialName("membership") val membership: NetworkHomeMembership? = null,
    @SerialName("presence") val presence: NetworkUserHomePresence? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateUserRequest(
    @SerialName("display_name") val displayName: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    @SerialName("membership") val membership: NetworkHomeMembership? = null,
    @SerialName("presence") val presence: NetworkUserHomePresence? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateUserRolesRequest(
    @SerialName("roles") val roles: List<NetworkUserRole>
)

@Serializable
public data class UpdateUserPermissionsRequest(
    @SerialName("permissions") val permissions: List<NetworkUserPermission>
)

@Serializable
public data class RevokeAccessRequest(
    @SerialName("reason") val reason: String? = null,
    @SerialName("effective_at") val effectiveAt: Instant? = null
)

@Serializable
public data class CreateAccessRequestRequest(
    @SerialName("requested_username") val requestedUsername: String? = null,
    @SerialName("requested_display_name") val requestedDisplayName: String? = null,
    @SerialName("requested_membership_type") val requestedMembershipType: NetworkHomeMembershipType = NetworkHomeMembershipType.REQUESTER,
    @SerialName("reason") val reason: String? = null
)

@Serializable
public data class DecideAccessRequest(
    @SerialName("decision_note") val decisionNote: String? = null
)
