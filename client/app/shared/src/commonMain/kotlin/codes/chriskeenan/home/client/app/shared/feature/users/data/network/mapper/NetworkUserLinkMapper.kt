package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserLink
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserLink

public fun NetworkUserLink.toUserLink(): UserLink = UserLink(
    uri = this.uri,
    title = this.title,
    description = this.description,
    icon = this.icon
)
