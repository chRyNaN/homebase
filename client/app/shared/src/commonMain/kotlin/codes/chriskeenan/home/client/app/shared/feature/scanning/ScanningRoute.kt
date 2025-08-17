package codes.chriskeenan.home.client.app.shared.feature.scanning

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun ScanningRoute(
    viewModel: ScanningViewModel = featureViewModel<ScanningViewModel, ScanningViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    ScanningScreen(
        state = state,
        modifier = modifier
    )
}