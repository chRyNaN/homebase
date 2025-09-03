package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun LandingRoute(
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    viewModel: LandingViewModel = featureViewModel<LandingViewModel, LandingViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    LandingScreen(
        state = state,
        modifier = modifier,
        onNavigateToSignIn = onSignIn,
        onNavigateToSignUp = onSignUp,
    )
}