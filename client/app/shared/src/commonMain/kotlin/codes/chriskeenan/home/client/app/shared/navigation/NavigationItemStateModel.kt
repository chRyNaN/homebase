package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.painter.Painter
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy

/**
 * Represents a state model for navigation items. This encapsulates a [Destination] instance and
 * state values associated with it for representing it in the UI.
 *
 * @property [destination] The [Destination] item.
 *
 * @property [badged] Whether the UI should display a badge for this [destination] item.
 *
 * @property [visible] Whether this [destination] is currently visible.
 *
 * @property [enabled] Whether this [destination] can be selected.
 *
 * @property [label] The label text to display for the navigation item.
 *
 * @property [icon] The icon [Painter] to display for the navigation item.
 */
@Immutable
public data class NavigationItemStateModel public constructor(
    public val destination: Destination,
    public val badged: Boolean = false,
    public val visible: Boolean = true,
    public val enabled: Boolean = true,
    public val label: (@Composable () -> String)? = null,
    public val icon: (@Composable () -> Painter)? = null,
)

/**
 * Determines whether this [NavigationItemStateModel.destination] is currently selected.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun NavigationItemStateModel.selected(currentDestination: NavDestination?): Boolean =
    currentDestination?.hierarchy?.any { it.hasRoute(this.destination::class) } == true

/**
 * Determines whether this [NavigationItemStateModel.destination] is currently selected.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun NavigationItemStateModel.selected(currentDestination: Destination?): Boolean =
    currentDestination == this.destination