package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchResultImages public constructor(
    @SerialName(value = "thumbnail") public val thumbnail: String? = null,
    @SerialName(value = "poster") public val poster: String? = null
)