package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Assistant
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tv
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import codes.chriskeenan.home.client.app.shared.feature.butler.ButlerDestination
import codes.chriskeenan.home.client.app.shared.feature.home.HomeDestination
import codes.chriskeenan.home.client.app.shared.feature.list.ListDestination
import codes.chriskeenan.home.client.app.shared.feature.media.MediaDestination
import codes.chriskeenan.home.client.app.shared.feature.search.SearchDestination
import codes.chriskeenan.home.client.app.shared.feature.settings.SettingsDestination
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.app_navigation_item_label_butler
import home.client.app.shared.generated.resources.app_navigation_item_label_home
import home.client.app.shared.generated.resources.app_navigation_item_label_list
import home.client.app.shared.generated.resources.app_navigation_item_label_media
import home.client.app.shared.generated.resources.app_navigation_item_label_search
import home.client.app.shared.generated.resources.app_navigation_item_label_settings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.stringResource

public interface NavigationItemProvider {

    public fun get(): Flow<List<NavigationItemStateModel>>

    public companion object
}

internal class DefaultNavigationItemProvider @Inject internal constructor() : NavigationItemProvider {

    override fun get(): Flow<List<NavigationItemStateModel>> = flowOf(
        listOf(
            NavigationItemStateModel(
                destination = HomeDestination,
                label = { stringResource(Res.string.app_navigation_item_label_home) },
                icon = { rememberVectorPainter(Icons.Default.Home) },
                category = NavigationItemCategory.Primary,
            ),
            NavigationItemStateModel(
                destination = MediaDestination,
                label = { stringResource(Res.string.app_navigation_item_label_media) },
                icon = { rememberVectorPainter(Icons.Default.Tv) },
                category = NavigationItemCategory.Primary,
            ),
            NavigationItemStateModel(
                destination = SearchDestination(),
                label = { stringResource(Res.string.app_navigation_item_label_search) },
                icon = { rememberVectorPainter(Icons.Default.Search) },
                category = NavigationItemCategory.Primary,
            ),
            NavigationItemStateModel(
                destination = ListDestination,
                label = { stringResource(Res.string.app_navigation_item_label_list) },
                icon = { rememberVectorPainter(Icons.AutoMirrored.Filled.List) },
                category = NavigationItemCategory.Primary,
            ),
            NavigationItemStateModel(
                destination = ButlerDestination,
                label = { stringResource(Res.string.app_navigation_item_label_butler) },
                icon = { rememberVectorPainter(Icons.Default.Assistant) },
                category = NavigationItemCategory.Primary,
            ),
            NavigationItemStateModel(
                destination = SettingsDestination,
                label = { stringResource(Res.string.app_navigation_item_label_settings) },
                icon = { rememberVectorPainter(Icons.Default.Settings) },
                category = NavigationItemCategory.Primary,
            ),
        )
    )
}