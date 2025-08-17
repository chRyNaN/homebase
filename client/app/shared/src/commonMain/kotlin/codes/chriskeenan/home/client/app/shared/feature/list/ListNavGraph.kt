package codes.chriskeenan.home.client.app.shared.feature.list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController

public fun NavGraphBuilder.list() {
    composable<ListDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberListComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFeatureComponent provides featureComponent) {
            ListRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}