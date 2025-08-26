package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserLink
import users.codes.chriskeenan.home.client.app.shared.feature.users.data.local.db.User_profile_link

public fun User_profile_link.toUserLink(): UserLink = UserLink(
    uri = this.uri,
    title = this.title,
    description = this.description,
    icon = this.icon
)
