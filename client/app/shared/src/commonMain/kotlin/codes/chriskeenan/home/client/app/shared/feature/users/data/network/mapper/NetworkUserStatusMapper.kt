package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserStatus

public fun NetworkUserStatus.toUserStatus(): UserStatus = UserStatus(
    status = this.status,
    emoji = this.emoji,
    updatedAt = this.updatedAt,
    startsAt = this.startsAt,
    endsAt = this.endsAt
)