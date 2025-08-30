package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserHomePresenceDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserHomePresenceStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserHomePresence
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserHomePresenceStatus

public fun UserHomePresenceDto.toUserHomePresence(): UserHomePresence = UserHomePresence(
    status = this.status.toUserHomePresenceStatus(),
    since = this.since,
    hint = this.hint
)

public fun UserHomePresenceStatusDto.toUserHomePresenceStatus(): UserHomePresenceStatus = when (this) {
    UserHomePresenceStatusDto.HOME -> UserHomePresenceStatus.HOME
    UserHomePresenceStatusDto.AWAY -> UserHomePresenceStatus.AWAY
    UserHomePresenceStatusDto.EXTENDED_AWAY -> UserHomePresenceStatus.EXTENDED_AWAY
    UserHomePresenceStatusDto.OFFLINE -> UserHomePresenceStatus.OFFLINE
    UserHomePresenceStatusDto.UNKNOWN -> UserHomePresenceStatus.UNKNOWN
}
