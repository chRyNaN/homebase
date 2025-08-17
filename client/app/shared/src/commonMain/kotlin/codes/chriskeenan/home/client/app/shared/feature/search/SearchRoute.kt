package codes.chriskeenan.home.client.app.shared.feature.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun SearchRoute(
    viewModel: SearchViewModel = featureViewModel<SearchViewModel, SearchViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    SearchScreen(
        state = state,
        modifier = modifier
    )
}