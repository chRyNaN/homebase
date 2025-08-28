package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkMediaUserData public constructor(
    @SerialName(value = "played") public val played: Boolean? = null,
    @SerialName(value = "play_count") public val playCount: Int? = null,
    @SerialName(value = "is_favorite") public val isFavorite: Boolean? = null,
    @SerialName(value = "last_played_date") public val lastPlayedDate: Instant? = null,
    // Where the user left off (Jellyfin uses ticks). Use duration_ms for UI if preferred.
    @SerialName(value = "playback_position_ticks") public val playbackPositionTicks: Long? = null,
    // Optional 1-10 user rating scale (Jellyfin-style)
    @SerialName(value = "user_rating") public val userRating: Int? = null,
    @SerialName(value = "note") public val note: String? = null,
)