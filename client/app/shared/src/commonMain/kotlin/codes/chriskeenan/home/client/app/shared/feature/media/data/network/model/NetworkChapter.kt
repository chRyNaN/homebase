package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkChapter public constructor(
    @SerialName(value = "start_ticks") public val startTicks: Long,
    @SerialName(value = "end_ticks") public val endTicks: Long? = null,
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "image") public val image: String? = null
)