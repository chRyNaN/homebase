package codes.chriskeenan.home.client.app.shared.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun SettingsRoute(
    viewModel: SettingsViewModel = featureViewModel<SettingsViewModel, SettingsViewModel.Factory> { factory ->
        factory.create()
    },
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.current.collectAsState()

    SettingsScreen(
        state = state,
        modifier = modifier
    )
}