package codes.chriskeenan.home.client.app.shared.feature.search.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.DefaultSearchSuggestion
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchResultItem
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.SearchSuggestion
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "Search Screen (Light)", showBackground = true)
@Preview(name = "Search Screen (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SearchScreenContentPreview() {
    HomeTheme {
        val demoSuggestions: List<SearchSuggestion> = listOf(
            DefaultSearchSuggestion(id = "1", query = "light", title = "Lights", description = "Devices"),
            DefaultSearchSuggestion(id = "2", query = "member", title = "Members", description = "People"),
        )
        val demoResults: List<SearchResultItem> = emptyList()

        SearchScreenContent(
            query = "li",
            isLoading = false,
            suggestions = demoSuggestions,
            results = demoResults,
            errorMessage = null,
            active = true,
            onQueryChange = {},
            onSearch = {},
            onClearQuery = {},
            onBack = {},
            onSelectSuggestion = {},
            onSelectResult = {},
            onActiveChange = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
