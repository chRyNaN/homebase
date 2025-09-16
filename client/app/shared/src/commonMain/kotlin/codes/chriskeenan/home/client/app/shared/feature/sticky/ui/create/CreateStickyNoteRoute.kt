package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.create

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun CreateStickyNoteRoute(
    modifier: Modifier = Modifier,
    viewModel: CreateStickyNoteViewModel = featureViewModel<CreateStickyNoteViewModel, CreateStickyNoteViewModel.Factory> { factory ->
        factory.create()
    },
) {
    val state by viewModel.uiState.current.collectAsState()

    CreateStickyNoteScreen(
        state = state,
        modifier = modifier
    )
}