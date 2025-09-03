package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.viewmodel.featureViewModel

@Composable
internal fun VerifyRoute(
    viewModel: VerifyViewModel = featureViewModel<VerifyViewModel, VerifyViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    VerifyScreen(
        state = state,
        modifier = modifier,
        onNavigateToHome = {

        }
    )
}