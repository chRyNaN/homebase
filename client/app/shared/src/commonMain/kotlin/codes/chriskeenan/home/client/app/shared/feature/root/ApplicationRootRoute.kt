package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun ApplicationRootRoute(
    viewModel: ApplicationRootViewModel = featureViewModel<ApplicationRootViewModel, ApplicationRootViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    ApplicationRootScreen(
        state = state,
        modifier = modifier
    )
}