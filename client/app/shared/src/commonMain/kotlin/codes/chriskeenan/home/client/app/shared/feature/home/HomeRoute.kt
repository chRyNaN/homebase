package codes.chriskeenan.home.client.app.shared.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun HomeRoute(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = featureViewModel<HomeViewModel, HomeViewModel.Factory> { factory ->
        factory.create()
    },
) {
    val state by viewModel.uiState.current.collectAsState()

    HomeScreen(
        state = state,
        modifier = modifier
    )
}