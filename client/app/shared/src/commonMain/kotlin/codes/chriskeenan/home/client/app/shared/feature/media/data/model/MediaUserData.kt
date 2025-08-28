package codes.chriskeenan.home.client.app.shared.feature.media.data.model

import kotlinx.datetime.Instant

public data class MediaUserData public constructor(
    public val played: Boolean? = null,
    public val playCount: Int? = null,
    public val isFavorite: Boolean? = null,
    public val lastPlayedDate: Instant? = null,
    // Where the user left off (Jellyfin uses ticks). Use duration_ms for UI if preferred.
    public val playbackPositionTicks: Long? = null,
    // Optional 1-10 user rating scale (Jellyfin-style)
    public val userRating: Int? = null,
    public val note: String? = null,
)