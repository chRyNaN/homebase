package codes.chriskeenan.home.client.app.shared.feature.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun NotificationsRoute(
    viewModel: NotificationsViewModel = featureViewModel<NotificationsViewModel, NotificationsViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    NotificationsScreen(
        state = state,
        modifier = modifier
    )
}