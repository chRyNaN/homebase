package codes.chriskeenan.home.client.app.shared.feature.search.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchUriTemplate public constructor(
    @SerialName(value = "template") public val template: String,
    @SerialName(value = "query") public val query: String = "{query}"
)