package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresence
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresenceStatus
import kotlinx.datetime.Instant

internal fun mapUserHomePresence(
    status: String?,
    sinceMillis: Long?,
    hint: String?,
): UserHomePresence? {
    if (status == null && sinceMillis == null && hint == null) return null
    val s = when (status) {
        "HOME" -> UserHomePresenceStatus.HOME
        "AWAY" -> UserHomePresenceStatus.AWAY
        "EXTENDED_AWAY" -> UserHomePresenceStatus.EXTENDED_AWAY
        "OFFLINE" -> UserHomePresenceStatus.OFFLINE
        "UNKNOWN", null -> UserHomePresenceStatus.UNKNOWN
        else -> UserHomePresenceStatus.UNKNOWN
    }
    return UserHomePresence(
        status = s,
        since = sinceMillis?.let { Instant.fromEpochMilliseconds(it) },
        hint = hint
    )
}
