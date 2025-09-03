package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.feature.auth.SignInDestination
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController

public fun NavGraphBuilder.landing() {
    composable<LandingDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberLandingComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFrontendFeatureComponent provides featureComponent) {
            LandingRoute(
                modifier = Modifier.fillMaxSize(),
                onSignIn = {
                    navController.navigate(SignInDestination)
                },
                onSignUp = {
                    navController.navigate(SignInDestination)
                },
            )
        }
    }
}