package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun SignInRoute(
    onNavigateToSignUp: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SignInViewModel = featureViewModel<SignInViewModel, SignInViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    SignInScreen(
        state = state,
        modifier = modifier,
        onIdentifierChange = viewModel::updateIdentifier,
        onUsePasskey = { },
        onSendCode = {},
        onNavigateToSignUp = onNavigateToSignUp,
        onNavigateToHome = onNavigateToHome,
    )
}