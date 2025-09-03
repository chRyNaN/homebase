package codes.chriskeenan.home.server.backend.feature.users.data.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class UserAlias public constructor(
    public val id: String,
    public val userId: String,
    public val protocol: UserAliasProtocol,
    public val domainId: String? = null,
    public val localPart: String,
    public val externalId: String? = null,
    public val displayName: String? = null,
    public val isPrimary: Boolean = false,
    public val visibility: UserAliasVisibility = UserAliasVisibility.PUBLIC,
    public val verifiedAt: Instant? = null,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val note: String? = null,
    public val images: UserImages? = null,
)

public enum class UserAliasProtocol {
    LOCAL,
    MATRIX,
    MASTODON,
    ATPROTO,
    ACTIVITYPUB,
    CUSTOM
}

public enum class UserAliasVisibility {
    PUBLIC,
    UNLISTED,
    PRIVATE
}