package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkSubtitleTrack public constructor(
    // Track identifier (Jellyfin: MediaStream.Id). May be null for external URLs.
    @SerialName(value = "id") public val id: String? = null,
    @SerialName(value = "index") public val index: Int? = null,
    @SerialName(value = "language") public val language: String? = null,
    @SerialName(value = "title") public val title: String? = null,
    @SerialName(value = "codec") public val codec: String? = null,
    @SerialName(value = "is_default") public val isDefault: Boolean? = null,
    @SerialName(value = "is_forced") public val isForced: Boolean? = null,
    // If provided, client can fetch subtitles directly (e.g., VTT/SRT URL)
    @SerialName(value = "external_url") public val externalUrl: String? = null
)