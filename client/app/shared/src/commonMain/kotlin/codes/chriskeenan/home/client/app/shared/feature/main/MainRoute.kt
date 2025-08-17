package codes.chriskeenan.home.client.app.shared.feature.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun MainRoute(
    viewModel: MainViewModel = featureViewModel<MainViewModel, MainViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    MainScreen(
        state = state,
        modifier = modifier
    )
}