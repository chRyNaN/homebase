package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlinx.datetime.Instant

public data class UserHomePresence public constructor(
    public val status: UserHomePresenceStatus = UserHomePresenceStatus.UNKNOWN,
    public val since: Instant? = null,
    // Optional location hint for large homes/apartments (e.g., area/zone name)
    public val hint: String? = null
)

public enum class UserHomePresenceStatus {
    HOME,
    AWAY,
    EXTENDED_AWAY,
    OFFLINE,
    UNKNOWN,
}