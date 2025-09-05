package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserStatus
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UserStatusDto.toUserStatus(): UserStatus = UserStatus(
    status = this.status,
    emoji = this.emoji,
    updatedAt = this.updatedAt,
    startsAt = this.startsAt,
    endsAt = this.endsAt
)

@OptIn(ExperimentalTime::class)
public fun UserStatus.toUserStatusDto(): UserStatusDto = UserStatusDto(
    status = this.status,
    emoji = this.emoji,
    updatedAt = this.updatedAt,
    startsAt = this.startsAt,
    endsAt = this.endsAt,
)