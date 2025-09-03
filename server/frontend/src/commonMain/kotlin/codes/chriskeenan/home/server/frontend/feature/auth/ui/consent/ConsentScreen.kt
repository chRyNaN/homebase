package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.core.ui.composable.showError
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import codes.chriskeenan.home.client.core.ui.theme.ambientBrandBackground
import codes.chriskeenan.home.client.core.ui.theme.isInDarkTheme
import codes.chriskeenan.home.server.frontend.feature.auth.ui.composable.FrontendScaffold

@Composable
internal fun ConsentScreen(
    state: ConsentStateModel,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    FrontendScaffold(
        modifier = modifier.ambientBrandBackground(darkTheme = HomeBaseTheme.isInDarkTheme()),
        snackbarHostState = snackbarHostState,
        onNavigateToHome = onNavigateToHome,
    ) {

        AnimatedVisibility(
            visible = state.isLoading,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            CircularProgressIndicator()
        }

        LaunchedEffect(state.errorMessage) {
            state.errorMessage?.let { error ->
                snackbarHostState.showError(error)
            }
        }
    }
}