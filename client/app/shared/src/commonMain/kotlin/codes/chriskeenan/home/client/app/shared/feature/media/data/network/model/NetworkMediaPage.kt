package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import codes.chriskeenan.home.client.app.shared.api.pagination.PageInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkMediaPage<T> public constructor(
    @SerialName(value = "items") public val items: List<T>,
    @SerialName(value = "info") public val info: PageInfo,
)