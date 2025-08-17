package codes.chriskeenan.home.client.app.shared.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun HomeRoute(
    viewModel: HomeViewModel = featureViewModel<HomeViewModel, HomeViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    HomeScreen(
        state = state,
        modifier = modifier
    )
}