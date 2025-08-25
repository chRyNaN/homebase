package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController

@Composable
public fun ApplicationRoot(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()

    CompositionLocalProvider(LocalNavController provides navController) {
        val featureComponent = rememberApplicationRootComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFeatureComponent provides featureComponent) {
            ApplicationRootRoute(
                modifier = modifier,
                navController = navController,
            )
        }
    }
}