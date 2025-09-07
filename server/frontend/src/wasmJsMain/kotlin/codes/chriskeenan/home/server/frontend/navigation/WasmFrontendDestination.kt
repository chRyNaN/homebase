package codes.chriskeenan.home.server.frontend.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.feature.auth.ConsentDestination
import codes.chriskeenan.home.server.frontend.feature.auth.SignInDestination
import codes.chriskeenan.home.server.frontend.feature.auth.SignUpDestination
import codes.chriskeenan.home.server.frontend.feature.auth.VerifyDestination
import codes.chriskeenan.home.server.frontend.feature.landing.LandingDestination
import kotlinx.browser.window
import org.w3c.dom.Location

public actual fun FrontendDestination.Companion.startDestination(): FrontendDestination =
    window.location.getDestination()

@Composable
public actual fun ObserveDestinationChangesForPlatform(
    navController: NavHostController,
) {
    LaunchedEffect(navController) {
        navController.currentBackStackEntryFlow.collect { entry ->
            // TODO: Update the URL path.
        }
    }
}

private fun Location.getDestination(): FrontendDestination {
    val path = this.pathname

    return when {
        path.isBlank() -> LandingDestination
        path == "/" -> LandingDestination
        path == "/auth/login" -> SignInDestination
        path == "/auth/signin" -> SignInDestination
        path == "/auth/signup" -> SignUpDestination
        path == "/auth/verify" -> VerifyDestination
        path == "/auth/consent" -> ConsentDestination
        else -> LandingDestination
    }
}