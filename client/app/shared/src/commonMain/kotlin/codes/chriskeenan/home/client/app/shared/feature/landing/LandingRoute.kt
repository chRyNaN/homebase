package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun LandingRoute(
    viewModel: LandingViewModel = featureViewModel<LandingViewModel, LandingViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    LandingScreen(
        modifier = modifier,
        state = state,
        onHostChange = viewModel::updateHost,
        onQrCodeScan = viewModel::scanQrCode,
        onLoginClick = viewModel::login
    )
}