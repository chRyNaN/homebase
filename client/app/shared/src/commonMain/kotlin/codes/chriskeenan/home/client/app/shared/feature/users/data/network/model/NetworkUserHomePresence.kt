package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserHomePresence public constructor(
    @SerialName(value = "status") public val status: NetworkUserHomePresenceStatus = NetworkUserHomePresenceStatus.UNKNOWN,
    @SerialName(value = "since") public val since: Instant? = null,
    // Optional location hint for large homes/apartments (e.g., area/zone name)
    @SerialName(value = "hint") public val hint: String? = null
)

@Serializable
public enum class NetworkUserHomePresenceStatus {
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