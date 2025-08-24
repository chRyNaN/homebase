package codes.chriskeenan.home.client.app.shared.feature.search.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchResult
import codes.chriskeenan.home.client.app.shared.feature.search.api.SearchSuggestion
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.search_action_clear
import home.client.app.shared.generated.resources.search_cd_back
import home.client.app.shared.generated.resources.search_empty_subtitle
import home.client.app.shared.generated.resources.search_empty_title
import home.client.app.shared.generated.resources.search_hint_query
import home.client.app.shared.generated.resources.search_section_results
import home.client.app.shared.generated.resources.search_section_suggestions
import home.client.app.shared.generated.resources.search_title
import org.jetbrains.compose.resources.stringResource

/**
 * Stateless, state-hoisted Search screen content.
 *
 * This composable renders a responsive search UI that works across mobile and desktop.
 * It does not own its business state – all state is hoisted via parameters and callbacks.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SearchScreenContent(
    // State (hoisted)
    query: String,
    isLoading: Boolean,
    suggestions: List<SearchSuggestion>,
    results: List<SearchResult>,
    errorMessage: String? = null,
    active: Boolean,

    // Actions (callbacks)
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onClearQuery: () -> Unit,
    onBack: () -> Unit,
    onSelectSuggestion: (SearchSuggestion) -> Unit,
    onSelectResult: (SearchResult) -> Unit,
    onActiveChange: (Boolean) -> Unit,

    // Optional UI params
    modifier: Modifier = Modifier,
    contentMaxWidth: Dp = 900.dp,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .widthIn(max = contentMaxWidth),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val hint = stringResource(Res.string.search_hint_query)
        val clearCd = stringResource(Res.string.search_action_clear)
        val backCd = stringResource(Res.string.search_cd_back)

        androidx.compose.material3.DockedSearchBar(
            query = query,
            onQueryChange = onQueryChange,
            onSearch = { onSearch(query) },
            active = active,
            onActiveChange = onActiveChange,
            placeholder = { Text(text = hint) },
            leadingIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.semantics { contentDescription = backCd }
                ) { Icon(Icons.Filled.ArrowBack, contentDescription = null) }
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(
                        onClick = onClearQuery,
                        modifier = Modifier.semantics { contentDescription = clearCd }
                    ) {
                        Icon(imageVector = Icons.Filled.Clear, contentDescription = null)
                    }
                }
            },
        ) {
            // Content inside the search suggestions/results surface
            if (isLoading) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Text(text = stringResource(Res.string.search_title), color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            if (errorMessage != null) {
                ElevatedCard(colors = CardDefaults.elevatedCardColors()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                Spacer(Modifier.height(8.dp))
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
            ) {
                if (suggestions.isNotEmpty()) {
                    item { SectionHeader(text = stringResource(Res.string.search_section_suggestions)) }
                    items(suggestions) { suggestion ->
                        SuggestionRow(
                            suggestion = suggestion,
                            onClick = { onSelectSuggestion(suggestion) }
                        )
                    }
                    item { Spacer(Modifier.height(8.dp)) }
                }

                if (results.isNotEmpty()) {
                    item { SectionHeader(text = stringResource(Res.string.search_section_results)) }
                    items(results) { result ->
                        ResultRow(
                            result = result,
                            onClick = { onSelectResult(result) }
                        )
                    }
                }

                if (suggestions.isEmpty() && results.isEmpty() && !isLoading && errorMessage == null) {
                    item { EmptyState() }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = stringResource(Res.string.search_empty_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = stringResource(Res.string.search_empty_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Immutable
private data class VisualItem(
    val title: String,
    val subtitle: String? = null,
    val leading: Painter? = null,
)

@Composable
private fun SuggestionRow(
    suggestion: SearchSuggestion,
    onClick: () -> Unit,
) {
    val item = VisualItem(
        title = suggestion.title ?: suggestion.query.orEmpty(),
        subtitle = suggestion.description,
        leading = null,
    )
    VisualRow(item = item, onClick = onClick)
}

@Composable
private fun ResultRow(
    result: SearchResult,
    onClick: () -> Unit,
) {
    val item = VisualItem(
        title = result.id,
        subtitle = null,
        leading = null,
    )
    VisualRow(item = item, onClick = onClick)
}

@Composable
private fun VisualRow(
    item: VisualItem,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val leading = item.leading
            if (leading != null) {
                Icon(
                    painter = leading,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(6.dp)
                )
                Spacer(Modifier.width(12.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                item.subtitle?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
