package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import codes.chriskeenan.home.client.app.shared.navigation.AppNavHost
import codes.chriskeenan.home.client.app.shared.navigation.AppNavigationScaffold
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Composable
internal fun ApplicationRootScreen(
    navController: NavHostController,
    state: ApplicationRootStateModel,
    modifier: Modifier = Modifier,
) {
    HomeTheme(
        preference = state.themePreference,
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        val showNavigationItems = state.navigationItems.any { item ->
            item.selected(currentDestination)
        }

        if (showNavigationItems) {
            AppNavigationScaffold(
                modifier = modifier,
                navigationItems = state.navigationItems,
                currentDestination = currentDestination,
                navController = navController,
            ) {
                AppNavHost(
                    modifier = Modifier.fillMaxSize(),
                    navController = navController
                )
            }
        } else {
            AppNavHost(
                modifier = modifier,
                navController = navController,
            )
        }
    }
}