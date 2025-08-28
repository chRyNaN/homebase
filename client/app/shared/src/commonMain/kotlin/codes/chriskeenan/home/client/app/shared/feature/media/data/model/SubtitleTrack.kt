package codes.chriskeenan.home.client.app.shared.feature.media.data.model

public data class SubtitleTrack public constructor(
    // Track identifier (Jellyfin: MediaStream.Id). May be null for external URLs.
    public val id: String? = null,
    public val index: Int? = null,
    public val language: String? = null,
    public val title: String? = null,
    public val codec: String? = null,
    public val isDefault: Boolean? = null,
    public val isForced: Boolean? = null,
    // If provided, client can fetch subtitles directly (e.g., VTT/SRT URL)
    public val externalUrl: String? = null
)