package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkCreatePlaybackSessionRequest public constructor(
    @SerialName(value = "item_id") public val itemId: String,
    // Optional: client capabilities user agent etc. Reserved for future expansion.
    @SerialName(value = "device_id") public val deviceId: String? = null,
    @SerialName(value = "quality") public val quality: String? = null // e.g., "auto", "1080p"
)