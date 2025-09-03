package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun SignUpRoute(
    onNavigateToHome: () -> Unit,
    viewModel: SignUpViewModel = featureViewModel<SignUpViewModel, SignUpViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    SignUpScreen(
        state = state,
        modifier = modifier,
        onNavigateToHome = onNavigateToHome,
    )
}