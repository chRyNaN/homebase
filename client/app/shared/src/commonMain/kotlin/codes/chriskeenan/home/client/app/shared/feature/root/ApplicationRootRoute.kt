package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController
import codes.chriskeenan.home.client.app.shared.util.featureViewModel

@Composable
internal fun ApplicationRootRoute(
    modifier: Modifier = Modifier,
    navController: NavHostController = LocalNavController.current,
    viewModel: ApplicationRootViewModel = featureViewModel<ApplicationRootViewModel, ApplicationRootViewModel.Factory> { factory ->
        factory.create()
    },
) {
    val state by viewModel.uiState.current.collectAsState()

    ApplicationRootScreen(
        modifier = modifier,
        navController = navController,
        state = state,
    )
}