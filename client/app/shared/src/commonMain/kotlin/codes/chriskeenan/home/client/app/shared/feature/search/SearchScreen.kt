package codes.chriskeenan.home.client.app.shared.feature.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.DefaultSearchSuggestion
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchResultItem
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.SearchSuggestion
import codes.chriskeenan.home.client.app.shared.feature.search.composable.SearchScreenContent

@Composable
internal fun SearchScreen(
    state: SearchStateModel,
    modifier: Modifier = Modifier,
) {
    var query by remember { mutableStateOf("") }
    var suggestions by remember { mutableStateOf<List<SearchSuggestion>>(emptyList()) }
    var results by remember { mutableStateOf<List<SearchResultItem>>(emptyList()) }
    var active by remember { mutableStateOf(true) }

    fun triggerSearch(text: String) {
        // For now, just fake suggestions/results to scaffold the UI
        suggestions = if (text.isBlank()) emptyList() else listOf(
            DefaultSearchSuggestion(id = "s1", query = text, title = "Search \"$text\"", description = "Tap to search"),
            DefaultSearchSuggestion(id = "s2", query = "$text lights", title = "$text lights", description = "Devices")
        )
        results = emptyList() // No real results yet
    }

    SearchScreenContent(
        query = query,
        isLoading = state.isLoading,
        suggestions = suggestions,
        results = results,
        errorMessage = state.errorMessage,
        active = active,
        onQueryChange = {
            query = it
            triggerSearch(it)
        },
        onSearch = { /* perform search */ },
        onClearQuery = {
            query = ""
            suggestions = emptyList()
            results = emptyList()
        },
        onBack = { /* no-op for now */ },
        onSelectSuggestion = { sel ->
            query = sel.title ?: sel.query.orEmpty()
            // Could navigate or execute search here
        },
        onSelectResult = { /* handle selection */ },
        onActiveChange = { active = it },
        modifier = modifier,
    )
}