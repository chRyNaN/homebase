package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImages
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserImages

public fun NetworkUserImages.toUserImages(): UserImages = UserImages(
    avatarUrl = this.avatarUrl,
    bannerUrl = this.bannerUrl,
    gravatarHash = this.gravatarHash
)
