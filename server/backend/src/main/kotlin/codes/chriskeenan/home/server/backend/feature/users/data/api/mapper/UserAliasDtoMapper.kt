package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserAliasProtocolDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserAliasDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserAliasVisibilityDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAliasProtocol
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAlias
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAliasVisibility
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UserAliasDto.toUserAlias(): UserAlias = UserAlias(
    id = this.id,
    userId = this.userId,
    protocol = this.protocol.toUserAliasProtocol(),
    domainId = this.domainId,
    localPart = this.localPart,
    externalId = this.externalId,
    displayName = this.displayName,
    isPrimary = this.isPrimary,
    visibility = this.visibility.toUserAliasVisibility(),
    verifiedAt = this.verifiedAt,
    createdAt = this.createdAt,
    updatedAt = this.updatedAt,
    note = this.note,
    images = this.images?.toUserImages()
)

public fun UserAliasProtocolDto.toUserAliasProtocol(): UserAliasProtocol =
    when (this) {
        UserAliasProtocolDto.LOCAL -> UserAliasProtocol.LOCAL
        UserAliasProtocolDto.MATRIX -> UserAliasProtocol.MATRIX
        UserAliasProtocolDto.MASTODON -> UserAliasProtocol.MASTODON
        UserAliasProtocolDto.ATPROTO -> UserAliasProtocol.ATPROTO
        UserAliasProtocolDto.ACTIVITYPUB -> UserAliasProtocol.ACTIVITYPUB
        UserAliasProtocolDto.CUSTOM -> UserAliasProtocol.CUSTOM
    }

public fun UserAliasVisibilityDto.toUserAliasVisibility(): UserAliasVisibility =
    when (this) {
        UserAliasVisibilityDto.PUBLIC -> UserAliasVisibility.PUBLIC
        UserAliasVisibilityDto.UNLISTED -> UserAliasVisibility.UNLISTED
        UserAliasVisibilityDto.PRIVATE -> UserAliasVisibility.PRIVATE
    }