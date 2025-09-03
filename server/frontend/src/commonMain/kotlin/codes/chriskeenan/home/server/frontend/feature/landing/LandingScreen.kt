package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.server.frontend.feature.landing.composable.LandingLayout

@Composable
internal fun LandingScreen(
    state: LandingStateModel,
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LandingLayout(
        modifier = modifier,
        domain = "home.example.com",
        onSignIn = {},
        onSignUp = {}
    )
}