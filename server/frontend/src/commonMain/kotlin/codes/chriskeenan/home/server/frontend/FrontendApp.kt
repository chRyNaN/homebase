package codes.chriskeenan.home.server.frontend

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import codes.chriskeenan.home.client.core.ui.theme.HomeTheme
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.di.LocalFrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.feature.auth.auth
import codes.chriskeenan.home.server.frontend.feature.landing.landing
import codes.chriskeenan.home.server.frontend.navigation.FrontendDestination
import codes.chriskeenan.home.server.frontend.navigation.LocalNavController
import codes.chriskeenan.home.server.frontend.navigation.ObserveDestinationChangesForPlatform
import codes.chriskeenan.home.server.frontend.navigation.startDestination

@Composable
public fun FrontendApp(
    applicationComponent: FrontendApplicationComponent,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    ObserveDestinationChangesForPlatform(
        navController = navController
    )

    CompositionLocalProvider(
        LocalFrontendApplicationComponent provides applicationComponent,
        LocalNavController provides navController,
    ) {
        HomeTheme {
            NavHost(
                modifier = modifier,
                navController = navController,
                startDestination = FrontendDestination.startDestination(),
            ) {
                auth()
                landing()
            }
        }
    }
}