package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchSuggestionImages public constructor(
    @SerialName(value = "thumbnail") public val thumbnail: String? = null,
    @SerialName(value = "poster") public val poster: String? = null
)