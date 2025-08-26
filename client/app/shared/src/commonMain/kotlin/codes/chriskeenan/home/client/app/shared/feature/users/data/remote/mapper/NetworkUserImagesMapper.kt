package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImages
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserImages

public fun NetworkUserImages.toUserImages(): UserImages = UserImages(
    avatarUrl = this.avatarUrl,
    bannerUrl = this.bannerUrl,
    gravatarHash = this.gravatarHash
)
