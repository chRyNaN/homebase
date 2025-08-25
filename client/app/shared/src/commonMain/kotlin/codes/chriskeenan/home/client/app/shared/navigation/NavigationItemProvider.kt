package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assistant
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tv
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import codes.chriskeenan.home.client.app.shared.feature.butler.ButlerDestination
import codes.chriskeenan.home.client.app.shared.feature.home.HomeDestination
import codes.chriskeenan.home.client.app.shared.feature.media.MediaDestination
import codes.chriskeenan.home.client.app.shared.feature.settings.SettingsDestination
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import me.tatarka.inject.annotations.Inject

public interface NavigationItemProvider {

    public fun get(): Flow<List<NavigationItemStateModel>>

    public companion object
}

internal class DefaultNavigationItemProvider @Inject internal constructor() : NavigationItemProvider {

    override fun get(): Flow<List<NavigationItemStateModel>> = flowOf(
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