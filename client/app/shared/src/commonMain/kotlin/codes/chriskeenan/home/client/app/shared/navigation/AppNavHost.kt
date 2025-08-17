package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.navigation
import codes.chriskeenan.home.client.app.shared.feature.auth.auth
import codes.chriskeenan.home.client.app.shared.feature.butler.butler
import codes.chriskeenan.home.client.app.shared.feature.home.HomeDestination
import codes.chriskeenan.home.client.app.shared.feature.home.home
import codes.chriskeenan.home.client.app.shared.feature.landing.LandingDestination
import codes.chriskeenan.home.client.app.shared.feature.landing.landing
import codes.chriskeenan.home.client.app.shared.feature.list.list
import codes.chriskeenan.home.client.app.shared.feature.main.MainDestination
import codes.chriskeenan.home.client.app.shared.feature.media.media
import codes.chriskeenan.home.client.app.shared.feature.notifications.notifications
import codes.chriskeenan.home.client.app.shared.feature.scanning.scanning
import codes.chriskeenan.home.client.app.shared.feature.search.search
import codes.chriskeenan.home.client.app.shared.feature.settings.settings

@Composable
internal fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: Destination = LandingDestination,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        landing()
        auth()
        scanning()

        navigation<MainDestination>(
            startDestination = HomeDestination
        ) {
            home()
            butler()
            list()
            media()
            notifications()
            search()
            settings()
        }
    }
}