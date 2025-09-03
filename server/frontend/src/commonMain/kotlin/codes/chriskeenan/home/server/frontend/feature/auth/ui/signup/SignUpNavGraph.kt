package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.feature.auth.SignUpDestination
import codes.chriskeenan.home.server.frontend.feature.landing.LandingDestination
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController

internal fun NavGraphBuilder.signUp() {
    composable<SignUpDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberSignUpComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFrontendFeatureComponent provides featureComponent) {
            SignUpRoute(
                modifier = Modifier.fillMaxSize(),
                onNavigateToHome = {
                    navController.navigate(LandingDestination) {
                        popUpTo(LandingDestination) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}