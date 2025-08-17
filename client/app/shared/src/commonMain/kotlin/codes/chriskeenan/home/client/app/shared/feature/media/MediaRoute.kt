package codes.chriskeenan.home.client.app.shared.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun MediaRoute(
    viewModel: MediaViewModel = featureViewModel<MediaViewModel, MediaViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    MediaScreen(
        state = state,
        modifier = modifier
    )
}