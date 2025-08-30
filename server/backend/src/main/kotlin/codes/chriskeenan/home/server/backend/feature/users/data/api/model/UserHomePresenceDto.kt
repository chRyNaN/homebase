package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserHomePresenceDto public constructor(
    @SerialName(value = "status") public val status: UserHomePresenceStatusDto = UserHomePresenceStatusDto.UNKNOWN,
    @SerialName(value = "since") public val since: Instant? = null,
    // Optional location hint for large homes/apartments (e.g., area/zone name)
    @SerialName(value = "hint") public val hint: String? = null
)

@Serializable
public enum class UserHomePresenceStatusDto {
    @SerialName("home")
    HOME,

    @SerialName("away")
    AWAY,

    @SerialName("extended_away")
    EXTENDED_AWAY,

    @SerialName("offline")
    OFFLINE,

    @SerialName("unknown")
    UNKNOWN,
}