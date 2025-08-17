package codes.chriskeenan.home.client.app.shared.feature.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun ListRoute(
    viewModel: ListViewModel = featureViewModel<ListViewModel, ListViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    ListScreen(
        state = state,
        modifier = modifier
    )
}