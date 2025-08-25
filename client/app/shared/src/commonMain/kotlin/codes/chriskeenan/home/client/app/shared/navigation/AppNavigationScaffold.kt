package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.theme.DefaultHorizontalPageSpacing
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.app_name
import home.client.app.shared.generated.resources.ic_app
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun AppNavigationScaffold(
    navigationItems: List<NavigationItemStateModel>,
    currentDestination: NavDestination?,
    navController: NavHostController,
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType = NavigationSuiteScaffoldDefaults.default(),
    navigationSuiteColors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
    drawerState: DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed),
    drawerScrollState: ScrollState = rememberScrollState(),
    drawerHeader: @Composable (ColumnScope.() -> Unit)? = { DefaultDrawerHeader() },
    content: @Composable () -> Unit
) {
    if (layoutType == NavigationSuiteType.NavigationDrawer) {
        ModalNavigationDrawer(
            modifier = modifier,
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    drawerState = drawerState,
                    drawerContainerColor = navigationSuiteColors.navigationDrawerContainerColor,
                    drawerContentColor = navigationSuiteColors.navigationDrawerContentColor,
                ) {
                    Column(
                        modifier = Modifier.verticalScroll(drawerScrollState)
                            .padding(horizontal = DefaultHorizontalPageSpacing)
                    ) {
                        if (drawerHeader != null) {
                            drawerHeader.invoke(this)

                            Spacer(modifier = Modifier.height(28.dp))
                        }

                        navigationItems.forEach { item ->
                            NavigationDrawerItem(
                                modifier = Modifier.padding(vertical = 4.dp)
                                    .pointerHoverIcon(PointerIcon.Hand),
                                icon = {
                                    item.icon?.invoke()?.let { painter ->
                                        Icon(
                                            painter = painter,
                                            contentDescription = item.contentDescription?.invoke()
                                        )
                                    }
                                },
                                label = {
                                    Text(
                                        text = item.label?.invoke() ?: ""
                                    )
                                },
                                badge = item.badge,
                                selected = item.selected(currentDestination),
                                onClick = {
                                    item.navigate(navController)

                                    coroutineScope.launch {
                                        drawerState.close()
                                    }
                                }
                            )
                        }
                    }
                }
            },
            content = {
                AppNavigationScaffoldContent(
                    modifier = modifier,
                    navigationItems = navigationItems.filter { item -> item.primary }
                        .take(5),
                    currentDestination = currentDestination,
                    navController = navController,
                    layoutType = layoutType,
                    content = content
                )
            }
        )
    } else {
        AppNavigationScaffoldContent(
            modifier = modifier,
            navigationItems = navigationItems,
            currentDestination = currentDestination,
            navController = navController,
            layoutType = layoutType,
            content = content
        )
    }
}

@Composable
private fun AppNavigationScaffoldContent(
    navigationItems: List<NavigationItemStateModel>,
    currentDestination: NavDestination?,
    navController: NavHostController,
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType = NavigationSuiteScaffoldDefaults.default(),
    content: @Composable () -> Unit
) {
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            navigationItems.forEach { item ->
                val label = item.label
                item(
                    selected = item.selected(currentDestination),
                    onClick = {
                        item.navigate(navController)
                    },
                    icon = {
                        item.icon?.invoke()?.let { painter ->
                            Icon(
                                painter = painter,
                                contentDescription = item.contentDescription?.invoke()
                            )
                        }
                    },
                    label = if (layoutType != NavigationSuiteType.NavigationBar && label != null) {
                        @Composable {
                            Text(
                                text = label()
                            )
                        }
                    } else {
                        null
                    },
                    badge = item.badge
                )
            }
        },
        layoutType = layoutType,
        content = content,
    )
}

@Composable
private fun DefaultDrawerHeader(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.background)
                    .padding(4.dp)
            ) {
                Image(
                    modifier = Modifier.matchParentSize(),
                    painter = painterResource(Res.drawable.ic_app),
                    contentDescription = null
                )
            }

            Text(
                modifier = Modifier.padding(start = 16.dp),
                text = stringResource(Res.string.app_name),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}