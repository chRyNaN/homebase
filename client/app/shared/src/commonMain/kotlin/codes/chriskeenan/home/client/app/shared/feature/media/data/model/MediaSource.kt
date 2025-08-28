package codes.chriskeenan.home.client.app.shared.feature.media.data.model

public data class MediaSource public constructor(
    public val id: String? = null,
    public val container: String? = null,
    public val protocol: String? = null,
    public val bitrate: Int? = null,
    public val videoCodec: String? = null,
    public val audioCodec: String? = null,
    public val width: Int? = null,
    public val height: Int? = null,
    public val durationMs: Long? = null,
    // Direct stream URL if available (may be signed/short-lived)
    public val streamUrl: String? = null,
    // Available captions/subtitles for this source
    public val subtitleTracks: List<SubtitleTrack>? = null
)