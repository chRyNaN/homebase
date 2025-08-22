package codes.chriskeenan.home.client.app.shared.api.media

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Request bodies for media endpoints when needed. Kept minimal for browsing/search use cases.
 */

@Serializable
public data class CreatePlaybackSessionRequest(
    @SerialName("item_id") val itemId: String,
    // Optional: client capabilities user agent etc. Reserved for future expansion.
    @SerialName("device_id") val deviceId: String? = null,
    @SerialName("quality") val quality: String? = null // e.g., "auto", "1080p"
)
