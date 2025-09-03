package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.feature.auth.SignInDestination
import codes.chriskeenan.home.server.frontend.feature.auth.SignUpDestination
import codes.chriskeenan.home.server.frontend.feature.landing.LandingDestination
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController

internal fun NavGraphBuilder.signIn() {
    composable<SignInDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberSignInComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFrontendFeatureComponent provides featureComponent) {
            SignInRoute(
                modifier = Modifier.fillMaxSize(),
                onNavigateToSignUp = {
                    navController.navigate(SignUpDestination)
                },
                onNavigateToHome = {
                    navController.navigate(LandingDestination) {
                        popUpTo(LandingDestination) {
                            inclusive = true
                        }
                    }
                },
            )
        }
    }
}