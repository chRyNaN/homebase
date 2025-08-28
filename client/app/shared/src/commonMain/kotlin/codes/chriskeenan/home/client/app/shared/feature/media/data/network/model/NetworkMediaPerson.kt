package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkMediaPerson public constructor(
    @SerialName(value = "id") public val id: String? = null,
    @SerialName(value = "name") public val name: String,
    // e.g., "Director", "Writer", "Actor"
    @SerialName(value = "role") public val role: String? = null,
    @SerialName(value = "type") public val type: String? = null,
    @SerialName(value = "image") public val image: String? = null
)