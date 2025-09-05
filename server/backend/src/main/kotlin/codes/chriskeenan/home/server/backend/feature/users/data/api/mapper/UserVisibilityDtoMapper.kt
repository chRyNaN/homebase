package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserVisibilityDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserVisibility

public fun UserVisibilityDto.toUserVisibility(): UserVisibility =
    when (this) {
        UserVisibilityDto.PUBLIC -> UserVisibility.PUBLIC
        UserVisibilityDto.HOME -> UserVisibility.HOME
        UserVisibilityDto.FOLLOWERS -> UserVisibility.FOLLOWERS
        UserVisibilityDto.UNLISTED -> UserVisibility.UNLISTED
        UserVisibilityDto.PRIVATE -> UserVisibility.PRIVATE
    }

public fun UserVisibility.toUserVisibilityDto(): UserVisibilityDto =
    when (this) {
        UserVisibility.PUBLIC -> UserVisibilityDto.PUBLIC
        UserVisibility.HOME -> UserVisibilityDto.HOME
        UserVisibility.FOLLOWERS -> UserVisibilityDto.FOLLOWERS
        UserVisibility.UNLISTED -> UserVisibilityDto.UNLISTED
        UserVisibility.PRIVATE -> UserVisibilityDto.PRIVATE
    }