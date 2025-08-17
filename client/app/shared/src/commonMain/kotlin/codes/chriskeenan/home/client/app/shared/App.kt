package codes.chriskeenan.home.client.app.shared

import androidx.compose.material3.Icon
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.navigation.AppNavHost
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController
import codes.chriskeenan.home.client.app.shared.navigation.NavigationItemProvider
import codes.chriskeenan.home.client.app.shared.navigation.default
import codes.chriskeenan.home.client.app.shared.navigation.selected
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Composable
public fun App(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    CompositionLocalProvider(
        LocalApplicationComponent provides applicationComponent,
        LocalPresentationComponent provides presentationComponent,
        LocalNavController provides navController,
    ) {
        HomeTheme {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            val layoutType = NavigationSuiteScaffoldDefaults.default()
            val navigationItemProvider = remember(layoutType) {
                NavigationItemProvider.default(layoutType)
            }
            val navigationItems by navigationItemProvider.get().collectAsState()
            val showNavigationItems = navigationItems.any { item ->
                item.selected(currentDestination)
            }
            if (showNavigationItems) {
                NavigationSuiteScaffold(
                    navigationSuiteItems = {
                        navigationItems.forEach { item ->
                            item(
                                selected = item.selected(currentDestination),
                                onClick = {
                                    navController.navigate(item.destination) {
                                        launchSingleTop = true
                                        restoreState = true
                                        popUpTo(navController.graph.id) {
                                            saveState = true
                                        }
                                    }
                                },
                                icon = {
                                    item.icon?.invoke()?.let { painter ->
                                        Icon(
                                            painter = painter,
                                            contentDescription = null
                                        )
                                    }
                                }
                            )
                        }
                    },
                    layoutType = layoutType,
                ) {
                    AppNavHost(
                        modifier = modifier,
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
}