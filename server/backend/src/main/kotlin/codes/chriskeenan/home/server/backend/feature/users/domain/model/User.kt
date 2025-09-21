package codes.chriskeenan.home.server.backend.feature.users.domain.model

import kotlinx.datetime.Instant
import kotlinx.serialization.json.JsonElement

public data class User public constructor(
    public val id: String,
    public val did: String? = null,
    public val username: String,
    public val displayName: String? = null,
    public val email: String? = null,
    public val phoneNumber: String? = null,
    public val contact: UserContactDetails? = null,
    public val images: UserImages? = null,
    public val roles: List<UserRole> = listOf(UserRole.MEMBER),
    public val permissions: List<UserPermission> = emptyList(),
    public val membership: HomeMembership? = null,
    public val presence: UserHomePresence? = null,
    public val relationships: List<UserRelationship> = emptyList(),
    public val createdAt: Instant? = null,
    public val updatedAt: Instant? = null,
    public val lastSeenAt: Instant? = null,
    public val traits: Map<String, JsonElement>? = null,
    public val profile: UserProfile? = null,
    public val status: UserStatus? = null,
    public val importantEvents: List<UserImportantEvent>? = null,
    public val aliases: List<UserAlias>? = null,
    public val visibility: UserVisibility = UserVisibility.PUBLIC,
)