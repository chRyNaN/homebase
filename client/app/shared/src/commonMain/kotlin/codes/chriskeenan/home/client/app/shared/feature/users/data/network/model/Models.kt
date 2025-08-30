package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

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
