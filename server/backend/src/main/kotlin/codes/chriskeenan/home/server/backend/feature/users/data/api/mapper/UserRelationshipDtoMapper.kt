package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserRelationshipDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserRelationshipVisibilityLevelDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserRelationship
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserRelationshipVisibilityLevel

public fun UserRelationshipDto.toUserRelationship(): UserRelationship = UserRelationship(
    toId = this.toId,
    value = this.value,
    details = this.details,
    visibilityLevel = this.visibilityLevel.toUserRelationshipVisibilityLevel(),
)

public fun UserRelationship.toUserRelationshipDto(): UserRelationshipDto = UserRelationshipDto(
    toId = this.toId,
    value = this.value,
    details = this.details,
    visibilityLevel = this.visibilityLevel.toUserRelationshipVisibilityLevelDto(),
)

public fun UserRelationshipVisibilityLevelDto.toUserRelationshipVisibilityLevel(): UserRelationshipVisibilityLevel =
    when (this) {
        UserRelationshipVisibilityLevelDto.PUBLIC -> UserRelationshipVisibilityLevel.PUBLIC
        UserRelationshipVisibilityLevelDto.HOME -> UserRelationshipVisibilityLevel.HOME
        UserRelationshipVisibilityLevelDto.ADMINS -> UserRelationshipVisibilityLevel.ADMINS
        UserRelationshipVisibilityLevelDto.PRIVATE -> UserRelationshipVisibilityLevel.PRIVATE
    }

public fun UserRelationshipVisibilityLevel.toUserRelationshipVisibilityLevelDto(): UserRelationshipVisibilityLevelDto =
    when (this) {
        UserRelationshipVisibilityLevel.PUBLIC -> UserRelationshipVisibilityLevelDto.PUBLIC
        UserRelationshipVisibilityLevel.HOME -> UserRelationshipVisibilityLevelDto.HOME
        UserRelationshipVisibilityLevel.ADMINS -> UserRelationshipVisibilityLevelDto.ADMINS
        UserRelationshipVisibilityLevel.PRIVATE -> UserRelationshipVisibilityLevelDto.PRIVATE
    }