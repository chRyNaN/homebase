package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun AuthRoute(
    viewModel: AuthViewModel = featureViewModel<AuthViewModel, AuthViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    AuthScreen(
        state = state,
        modifier = modifier
    )
}