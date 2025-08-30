package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserImagesDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserImages

public fun UserImagesDto.toUserImages(): UserImages = UserImages(
    avatarUrl = this.avatarUrl,
    bannerUrl = this.bannerUrl,
    gravatarHash = this.gravatarHash
)
