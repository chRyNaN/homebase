package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun ConsentRoute(
    onNavigateToHome: () -> Unit,
    viewModel: ConsentViewModel = featureViewModel<ConsentViewModel, ConsentViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    ConsentScreen(
        state = state,
        modifier = modifier,
        onNavigateToHome = onNavigateToHome,
    )
}