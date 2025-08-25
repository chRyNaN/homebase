package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.painter.Painter
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.NavOptionsBuilder

/**
 * Represents a state model for navigation items. This encapsulates a [Destination] instance and
 * state values associated with it for representing it in the UI.
 *
 * @property [navigate] Navigates to the destination associated with this [NavigationItemStateModel].
 *
 * @property [selected] Determines whether this [NavigationItemStateModel] is currently selected.
 *
 * @property [visible] Whether this destination is currently visible.
 *
 * @property [enabled] Whether this destination can be selected.
 *
 * @property [badge] A [Composable] function that displays the badge for the navigation item.
 *
 * @property [label] The label text to display for the navigation item.
 *
 * @property [contentDescription] The content description for the navigation item.
 *
 * @property [icon] The icon [Painter] to display for the navigation item.
 */
@Immutable
public data class NavigationItemStateModel public constructor(
    public val navigate: (navController: NavHostController) -> Unit = {},
    public val selected: (NavDestination?) -> Boolean,
    public val visible: Boolean = true,
    public val enabled: Boolean = true,
    public val category: NavigationItemCategory = NavigationItemCategory.Primary,
    public val badge: (@Composable () -> Unit)? = null,
    public val label: (@Composable () -> String)? = null,
    public val contentDescription: (@Composable () -> String)? = null,
    public val icon: (@Composable () -> Painter)? = null,
)

public inline fun <reified D : Destination> NavigationItemStateModel(
    crossinline destination: () -> D,
    crossinline navigationBuilder: NavOptionsBuilder.(navController: NavHostController) -> Unit = { navController ->
        launchSingleTop = true
        restoreState = true
        popUpTo(navController.graph.id) {
            saveState = true
        }
    },
    visible: Boolean = true,
    enabled: Boolean = true,
    category: NavigationItemCategory = NavigationItemCategory.Primary,
    noinline badge: (@Composable () -> Unit)? = null,
    noinline label: (@Composable () -> String)? = null,
    noinline contentDescription: (@Composable () -> String)? = null,
    noinline icon: (@Composable () -> Painter)? = null,
): NavigationItemStateModel = NavigationItemStateModel(
    navigate = { navController ->
        navController.navigate(destination()) {
            navigationBuilder(navController)
        }
    },
    selected = { currentDestination ->
        currentDestination?.hierarchy?.any { it.hasRoute(D::class) } == true
    },
    visible = visible,
    enabled = enabled,
    category = category,
    badge = badge,
    label = label,
    contentDescription = contentDescription,
    icon = icon
)

public inline fun <reified D : Destination> NavigationItemStateModel(
    destination: D,
    crossinline navigationBuilder: NavOptionsBuilder.(navController: NavHostController) -> Unit = { navController ->
        launchSingleTop = true
        restoreState = true
        popUpTo(navController.graph.id) {
            saveState = true
        }
    },
    visible: Boolean = true,
    enabled: Boolean = true,
    category: NavigationItemCategory = NavigationItemCategory.Primary,
    noinline badge: (@Composable () -> Unit)? = null,
    noinline label: (@Composable () -> String)? = null,
    noinline contentDescription: (@Composable () -> String)? = null,
    noinline icon: (@Composable () -> Painter)? = null,
): NavigationItemStateModel = NavigationItemStateModel<D>(
    destination = { destination },
    navigationBuilder = navigationBuilder,
    visible = visible,
    enabled = enabled,
    category = category,
    badge = badge,
    label = label,
    contentDescription = contentDescription,
    icon = icon,
)

public val NavigationItemStateModel.primary: Boolean
    inline get() = this.category == NavigationItemCategory.Primary