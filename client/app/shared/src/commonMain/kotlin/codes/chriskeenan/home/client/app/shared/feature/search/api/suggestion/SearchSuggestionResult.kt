package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchSuggestionResult(
    @SerialName(value = "suggestions") public val suggestions: List<SearchSuggestion> = emptyList()
)