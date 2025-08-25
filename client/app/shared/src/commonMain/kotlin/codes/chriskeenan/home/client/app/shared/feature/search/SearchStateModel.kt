package codes.chriskeenan.home.client.app.shared.feature.search

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchPage
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchResult
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.SearchSuggestion
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel

@Immutable
internal data class SearchStateModel(
    val query: TextFieldStateModel = TextFieldStateModel(),
    val suggestions: List<SearchSuggestion> = emptyList(),
    val page: SearchPage? = null,
    val isSuggesting: Boolean = false,
    val isSearching: Boolean = false,
    val errorMessage: String? = null
)

internal inline val SearchStateModel.results: List<SearchResult>
    get() = page?.results ?: emptyList()

internal inline val SearchStateModel.canLoadMore: Boolean
    get() = page?.info?.hasNext ?: false