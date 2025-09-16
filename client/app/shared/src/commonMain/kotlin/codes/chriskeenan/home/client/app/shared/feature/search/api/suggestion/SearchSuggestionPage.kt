package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import codes.chriskeenan.home.shared.contract.pagination.Page
import codes.chriskeenan.home.shared.contract.pagination.PageInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchSuggestionPage(
    @SerialName(value = "suggestions") public val suggestions: List<SearchSuggestion> = emptyList(),
    @SerialName(value = "info") public val info: PageInfo = PageInfo(),
) : Page<SearchSuggestion> {

    override suspend fun get(): List<SearchSuggestion> = suggestions
}