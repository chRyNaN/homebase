package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkMediaImageSet public constructor(
    // Full URLs the client can load directly
    @SerialName(value = "primary") public val primary: String? = null,
    @SerialName(value = "backdrop") public val backdrop: String? = null,
    @SerialName(value = "banner") public val banner: String? = null,
    @SerialName(value = "logo") public val logo: String? = null,
    @SerialName(value = "thumb") public val thumb: String? = null
)