package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkUser public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "did") public val did: String? = null,
    @SerialName(value = "username") public val username: String,
    @SerialName(value = "display_name") public val displayName: String? = null,
    @SerialName(value = "email") public val email: String? = null,
    @SerialName(value = "phone_number") public val phoneNumber: String? = null,
    @SerialName(value = "contact") public val contact: NetworkUserContactDetails? = null,
    @SerialName(value = "images") public val images: NetworkUserImages? = null,
    @SerialName(value = "roles") public val roles: List<NetworkUserRole> = listOf(NetworkUserRole.MEMBER),
    @SerialName(value = "permissions") public val permissions: List<NetworkUserPermission> = emptyList(),
    @SerialName(value = "membership") public val membership: NetworkHomeMembership? = null,
    @SerialName(value = "presence") public val presence: NetworkUserHomePresence? = null,
    @SerialName(value = "relationships") public val relationships: List<NetworkUserRelationship> = emptyList(),
    @SerialName(value = "created_at") public val createdAt: Instant? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "last_seen_at") public val lastSeenAt: Instant? = null,
    // Arbitrary client/server metadata
    @SerialName(value = "traits") public val traits: Map<String, JsonElement>? = null,
    @SerialName(value = "profile") public val profile: NetworkUserProfile? = null,
    @SerialName(value = "status") public val status: NetworkUserStatus? = null,
    @SerialName(value = "important_events") public val importantEvents: List<NetworkUserImportantEvent>? = null,
)