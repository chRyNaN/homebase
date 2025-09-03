package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Serializable
@OptIn(ExperimentalTime::class)
public data class UserAliasDto public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "user_id") public val userId: String,
    @SerialName(value = "protocol") public val protocol: UserAliasProtocolDto,
    @SerialName(value = "domain_id") public val domainId: String? = null,
    @SerialName(value = "local_part") public val localPart: String,
    @SerialName(value = "external_id") public val externalId: String? = null,
    @SerialName(value = "display_name") public val displayName: String? = null,
    @SerialName(value = "primary") public val isPrimary: Boolean = false,
    @SerialName(value = "visibility") public val visibility: UserAliasVisibilityDto = UserAliasVisibilityDto.PUBLIC,
    @SerialName(value = "verified_at") public val verifiedAt: Instant? = null,
    @SerialName(value = "created_at") public val createdAt: Instant,
    @SerialName(value = "updated_at") public val updatedAt: Instant,
    @SerialName(value = "note") public val note: String? = null,
    @SerialName(value = "images") public val images: UserImagesDto? = null,
)

@Serializable
public enum class UserAliasProtocolDto {

    @SerialName(value = "local")
    LOCAL,

    @SerialName(value = "matrix")
    MATRIX,

    @SerialName(value = "mastodon")
    MASTODON,

    @SerialName(value = "at_proto")
    ATPROTO,

    @SerialName(value = "activity_pub")
    ACTIVITYPUB,

    @SerialName(value = "custom")
    CUSTOM
}

@Serializable
public enum class UserAliasVisibilityDto {
    @SerialName(value = "public")
    PUBLIC,

    @SerialName(value = "unlisted")
    UNLISTED,

    @SerialName(value = "private")
    PRIVATE
}