package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.server.frontend.di.LocalFrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.feature.auth.VerifyDestination
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController

internal fun NavGraphBuilder.verify() {
    composable<VerifyDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberVerifyComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFrontendFeatureComponent provides featureComponent) {
            VerifyRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}