package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController

public fun NavGraphBuilder.auth() {
    composable<AuthDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberAuthComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFrontendFeatureComponent provides featureComponent) {
            AuthRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}