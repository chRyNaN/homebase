package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.api.model.UserStatusDto
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserStatus
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UserStatusDto.toUserStatus(): UserStatus = UserStatus(
    status = this.status,
    emoji = this.emoji,
    iconUri = this.iconUri,
    color = this.color,
    doNotDisturb = this.doNotDisturb.toDoNotDisturb(),
    updatedAt = this.updatedAt,
    startsAt = this.startsAt,
    endsAt = this.endsAt
)

@OptIn(ExperimentalTime::class)
public fun UserStatus.toUserStatusDto(): UserStatusDto = UserStatusDto(
    status = this.status,
    emoji = this.emoji,
    iconUri = this.iconUri,
    color = this.color,
    doNotDisturb = this.doNotDisturb.toDoNotDisturbDto(),
    updatedAt = this.updatedAt,
    startsAt = this.startsAt,
    endsAt = this.endsAt,
)