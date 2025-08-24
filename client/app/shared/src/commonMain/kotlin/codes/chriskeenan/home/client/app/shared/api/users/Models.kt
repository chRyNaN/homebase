package codes.chriskeenan.home.client.app.shared.api.users

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Users domain for the Smart Home application.
 * - Supports roles and fine-grained permissions.
 * - Models temporary memberships and access requests.
 * - Captures presence and optional social/family relationships among users.
 */

// ---- Enums ----

@Serializable
public enum class UserRole {
    @SerialName("owner")
    OWNER,

    @SerialName("admin")
    ADMIN,

    @SerialName("member")
    MEMBER,

    @SerialName("viewer")
    VIEWER,

    @SerialName("guest")
    GUEST,

    @SerialName("service")
    SERVICE,
}

@JvmInline
@Serializable
public value class UserPermission public constructor(
    public val value: String
)

@Serializable
public enum class PresenceStatus {
    @SerialName("home")
    HOME,

    @SerialName("away")
    AWAY,

    @SerialName("extended_away")
    EXTENDED_AWAY,

    @SerialName("offline")
    OFFLINE,

    @SerialName("unknown")
    UNKNOWN,
}

@Serializable
public enum class MembershipType {
    @SerialName("member")
    MEMBER,

    @SerialName("temporary")
    TEMPORARY,

    @SerialName("requester")
    REQUESTER,

    @SerialName("service")
    SERVICE,
}

@Serializable
public enum class AccessState {
    @SerialName("active")
    ACTIVE,

    @SerialName("suspended")
    SUSPENDED,

    @SerialName("revoked")
    REVOKED,

    @SerialName("pending_invitation")
    PENDING_INVITATION,

    @SerialName("pending_approval")
    PENDING_APPROVAL,

    @SerialName("expired")
    EXPIRED,
}

// ---- Core Models ----

@Serializable
public data class User(
    @SerialName("id") val id: String,
    @SerialName("did") val did: String? = null,

    @SerialName("username") val username: String,
    @SerialName("display_name") val displayName: String? = null,

    @SerialName("contact") val contact: UserContactDetails? = null,
    @SerialName("links") val links: List<UserLink> = emptyList(),
    @SerialName("images") val images: UserImages? = null,

    @SerialName("roles") val roles: List<UserRole> = listOf(UserRole.MEMBER),
    @SerialName("permissions") val permissions: List<UserPermission> = emptyList(),

    @SerialName("membership") val membership: Membership? = null,
    @SerialName("presence") val presence: Presence? = null,
    @SerialName("relationships") val relationships: List<UserRelationship> = emptyList(),

    @SerialName("created") val created: Instant? = null,
    @SerialName("updated") val updated: Instant? = null,
    @SerialName("last_seen") val lastSeen: Instant? = null,

    // Arbitrary client/server metadata
    @SerialName("traits") val traits: Map<String, JsonElement>? = null
)

@Serializable
public data class UserImages(
    @SerialName("avatar") val avatarUrl: String? = null,
    @SerialName("banner") val bannerUrl: String? = null,
    @SerialName(value = "gravatar_hash") val gravatarHash: String? = null
)

/**
 * Represents a link, or URI, and information about the link.
 *
 * @property [uri] The URI [String].
 *
 * @property [title] An optional title value that should be displayed in the UI, instead of the [uri] value. Defaults
 * to `null`.
 *
 * @property [description] An optional description value, that should be displayed in the UI, that provides extra
 * context about the link. Defaults to `null`.
 *
 * @property [icon] An optional URI [String] pointing to an icon to display for this link in the UI. Defaults to
 * `null`.
 */
@Serializable
public data class UserLink public constructor(
    @SerialName(value = "uri") val uri: String,
    @SerialName(value = "title") val title: String? = null,
    @SerialName(value = "description") val description: String? = null,
    @SerialName(value = "icon") val icon: String? = null
)

@Serializable
public data class UserContactDetails public constructor(
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
)

@Serializable
public data class Membership(
    @SerialName("type") val type: MembershipType = MembershipType.MEMBER,
    // For temporary or requester types
    @SerialName("starts_at") val startsAt: Instant? = null,
    @SerialName("ends_at") val endsAt: Instant? = null,
    @SerialName("access_state") val accessState: AccessState = AccessState.ACTIVE,
    @SerialName("note") val note: String? = null
)

@Serializable
public data class Presence(
    @SerialName("status") val status: PresenceStatus = PresenceStatus.UNKNOWN,
    @SerialName("since") val since: Instant? = null,
    // Optional location hint for large homes/apartments (e.g., area/zone name)
    @SerialName("hint") val hint: String? = null
)

@Serializable
public data class UserRelationship(
    @SerialName("to_id") val toId: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String? = null
)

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
    @SerialName("requested_membership_type") val requestedMembershipType: MembershipType = MembershipType.REQUESTER,

    @SerialName("status") val status: AccessRequestStatus = AccessRequestStatus.PENDING,
    @SerialName("reason") val reason: String? = null,

    @SerialName("created") val created: Instant? = null,
    @SerialName("decided_by_user_id") val decidedByUserId: String? = null,
    @SerialName("decided_at") val decidedAt: Instant? = null,
    @SerialName("decision_note") val decisionNote: String? = null
)

// ---- Aggregate / Summary ----

@Serializable
public data class HomeUsersSummary(
    @SerialName("total_users") val totalUsers: Int,
    @SerialName("active_members") val activeMembers: Int,
    @SerialName("temporary_users") val temporaryUsers: Int,
    @SerialName("admins") val admins: Int,
    @SerialName("pending_requests") val pendingRequests: Int,
    @SerialName("present_now") val presentNow: Int,
    @SerialName("home_user_ids") val homeUserIds: List<String> = emptyList()
)

// ---- Request DTOs ----

@Serializable
public data class CreateUserRequest(
    @SerialName("username") val username: String,
    @SerialName("display_name") val displayName: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    @SerialName("roles") val roles: List<UserRole> = listOf(UserRole.MEMBER),
    @SerialName("permissions") val permissions: List<UserPermission> = emptyList(),
    @SerialName("membership") val membership: Membership? = null,
    @SerialName("presence") val presence: Presence? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateUserRequest(
    @SerialName("display_name") val displayName: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    @SerialName("membership") val membership: Membership? = null,
    @SerialName("presence") val presence: Presence? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateUserRolesRequest(
    @SerialName("roles") val roles: List<UserRole>
)

@Serializable
public data class UpdateUserPermissionsRequest(
    @SerialName("permissions") val permissions: List<UserPermission>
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
    @SerialName("requested_membership_type") val requestedMembershipType: MembershipType = MembershipType.REQUESTER,
    @SerialName("reason") val reason: String? = null
)

@Serializable
public data class DecideAccessRequest(
    @SerialName("decision_note") val decisionNote: String? = null
)
