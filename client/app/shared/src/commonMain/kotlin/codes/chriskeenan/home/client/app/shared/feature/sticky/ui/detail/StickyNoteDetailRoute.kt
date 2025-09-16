package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun StickyNoteDetailRoute(
    modifier: Modifier = Modifier,
    viewModel: StickyNoteDetailViewModel = featureViewModel<StickyNoteDetailViewModel, StickyNoteDetailViewModel.Factory> { factory ->
        factory.create()
    },
) {
    val state by viewModel.uiState.current.collectAsState()

    StickyNoteDetailScreen(
        state = state,
        modifier = modifier
    )
}