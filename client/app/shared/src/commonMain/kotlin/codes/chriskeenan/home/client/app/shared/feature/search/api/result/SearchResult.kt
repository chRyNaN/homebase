package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchResult(
    @SerialName(value = "items") public val items: List<SearchResultItem> = emptyList(),
    // TODO: canLoadMore, etc.
)
