package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun StickyNoteListRoute(
    modifier: Modifier = Modifier,
    viewModel: StickyNoteListViewModel = featureViewModel<StickyNoteListViewModel, StickyNoteListViewModel.Factory> { factory ->
        factory.create()
    },
) {
    val state by viewModel.uiState.current.collectAsState()

    StickyNoteListScreen(
        state = state,
        modifier = modifier
    )
}