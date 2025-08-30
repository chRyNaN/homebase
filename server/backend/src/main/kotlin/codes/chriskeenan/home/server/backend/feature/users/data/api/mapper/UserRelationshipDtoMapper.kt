package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserRelationshipDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserRelationship

public fun UserRelationshipDto.toUserRelationship(): UserRelationship = UserRelationship(
    toId = this.toId,
    value = this.value,
    details = this.details
)
