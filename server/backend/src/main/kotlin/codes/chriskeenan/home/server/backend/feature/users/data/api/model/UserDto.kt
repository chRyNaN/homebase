package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class UserDto public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "did") public val did: String? = null,
    @SerialName(value = "username") public val username: String,
    @SerialName(value = "display_name") public val displayName: String? = null,
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
    @SerialName(value = "contact") public val contact: UserContactDetailsDto? = null,
    @SerialName(value = "images") public val images: UserImagesDto? = null,
    @SerialName(value = "roles") public val roles: List<UserRoleDto> = listOf(UserRoleDto.MEMBER),
    @SerialName(value = "permissions") public val permissions: List<UserPermissionDto> = emptyList(),
    @SerialName(value = "membership") public val membership: HomeMembershipDto? = null,
    @SerialName(value = "presence") public val presence: UserHomePresenceDto? = null,
    @SerialName(value = "relationships") public val relationships: List<UserRelationshipDto> = emptyList(),
    @SerialName(value = "created_at") public val createdAt: Instant? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "last_seen_at") public val lastSeenAt: Instant? = null,
    @SerialName(value = "traits") public val traits: Map<String, JsonElement>? = null,
    @SerialName(value = "profile") public val profile: UserProfileDto? = null,
    @SerialName(value = "status") public val status: UserStatusDto? = null,
    @SerialName(value = "important_events") public val importantEvents: List<UserImportantEventDto>? = null,
    @SerialName(value = "visibility") public val visibility: UserVisibilityDto = UserVisibilityDto.PUBLIC,
)