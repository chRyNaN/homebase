package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkMediaSource public constructor(
    @SerialName(value = "id") public val id: String? = null,
    @SerialName(value = "container") public val container: String? = null,
    @SerialName(value = "protocol") public val protocol: String? = null,
    @SerialName(value = "bitrate") public val bitrate: Int? = null,
    @SerialName(value = "video_codec") public val videoCodec: String? = null,
    @SerialName(value = "audio_codec") public val audioCodec: String? = null,
    @SerialName(value = "width") public val width: Int? = null,
    @SerialName(value = "height") public val height: Int? = null,
    @SerialName(value = "duration_ms") public val durationMs: Long? = null,
    // Direct stream URL if available (may be signed/short-lived)
    @SerialName(value = "stream_url") public val streamUrl: String? = null,
    // Available captions/subtitles for this source
    @SerialName(value = "subtitle_tracks") public val subtitleTracks: List<NetworkSubtitleTrack>? = null
)