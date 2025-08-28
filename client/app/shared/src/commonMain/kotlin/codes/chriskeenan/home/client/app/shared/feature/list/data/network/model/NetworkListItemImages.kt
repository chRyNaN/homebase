package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkListItemImages public constructor(
    @SerialName("icon") public val icon: String? = null,
    @SerialName("banner") public val banner: String? = null,
)