package codes.chriskeenan.home.client.app.shared.feature.butler

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun ButlerRoute(
    viewModel: ButlerViewModel = featureViewModel<ButlerViewModel, ButlerViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    ButlerScreen(
        state = state,
        modifier = modifier
    )
}