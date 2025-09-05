package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserLinkDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserLink

public fun UserLinkDto.toUserLink(): UserLink = UserLink(
    uri = this.uri,
    title = this.title,
    description = this.description,
    icon = this.icon
)

public fun UserLink.UserLinkDto(): UserLinkDto = UserLinkDto(
    uri = this.uri,
    title = this.title,
    description = this.description,
    icon = this.icon
)