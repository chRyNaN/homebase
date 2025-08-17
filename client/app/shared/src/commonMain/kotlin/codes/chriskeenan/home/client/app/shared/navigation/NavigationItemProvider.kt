package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assistant
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import codes.chriskeenan.home.client.app.shared.feature.butler.ButlerDestination
import codes.chriskeenan.home.client.app.shared.feature.home.HomeDestination
import codes.chriskeenan.home.client.app.shared.feature.media.MediaDestination
import codes.chriskeenan.home.client.app.shared.feature.settings.SettingsDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

public interface NavigationItemProvider {

    public fun get(): StateFlow<List<NavigationItemStateModel>>

    public companion object
}

public fun NavigationItemProvider.Companion.default(layoutType: NavigationSuiteType): NavigationItemProvider =
    DefaultNavigationItemProvider(layoutType = layoutType)

internal class DefaultNavigationItemProvider internal constructor(
    private val layoutType: NavigationSuiteType
) : NavigationItemProvider {

    override fun get(): StateFlow<List<NavigationItemStateModel>> =
        MutableStateFlow(
            listOf(
                NavigationItemStateModel(
                    destination = HomeDestination,
                    icon = { rememberVectorPainter(Icons.Default.Home) }
                ),
                NavigationItemStateModel(
                    destination = MediaDestination,
                    icon = { rememberVectorPainter(Icons.Default.Tv) }),
                NavigationItemStateModel(
                    destination = ButlerDestination,
                    icon = { rememberVectorPainter(Icons.Default.Assistant) }),
                NavigationItemStateModel(
                    destination = SettingsDestination,
                    icon = { rememberVectorPainter(Icons.Default.Settings) }),
            )
        )
}