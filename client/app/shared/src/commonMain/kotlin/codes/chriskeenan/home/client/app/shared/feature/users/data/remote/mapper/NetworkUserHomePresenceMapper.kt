package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresence
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresenceStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserHomePresence
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserHomePresenceStatus

public fun NetworkUserHomePresence.toUserHomePresence(): UserHomePresence = UserHomePresence(
    status = this.status.toUserHomePresenceStatus(),
    since = this.since,
    hint = this.hint
)

public fun NetworkUserHomePresenceStatus.toUserHomePresenceStatus(): UserHomePresenceStatus = when (this) {
    NetworkUserHomePresenceStatus.HOME -> UserHomePresenceStatus.HOME
    NetworkUserHomePresenceStatus.AWAY -> UserHomePresenceStatus.AWAY
    NetworkUserHomePresenceStatus.EXTENDED_AWAY -> UserHomePresenceStatus.EXTENDED_AWAY
    NetworkUserHomePresenceStatus.OFFLINE -> UserHomePresenceStatus.OFFLINE
    NetworkUserHomePresenceStatus.UNKNOWN -> UserHomePresenceStatus.UNKNOWN
}
