package codes.chriskeenan.home.client.app.shared.feature.settings

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController

public fun NavGraphBuilder.settings() {
    composable<SettingsDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberSettingsComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFeatureComponent provides featureComponent) {
            SettingsRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}