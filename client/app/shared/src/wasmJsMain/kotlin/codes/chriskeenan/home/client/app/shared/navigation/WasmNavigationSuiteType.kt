package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp

@Composable
public actual fun NavigationSuiteScaffoldDefaults.default(): NavigationSuiteType {
    val containerPx = LocalWindowInfo.current.containerSize
    val widthDp = with(LocalDensity.current) { containerPx.width.toDp() }

    return if (widthDp < 600.dp) {
        NavigationSuiteType.NavigationBar
    } else if (widthDp < 850.dp) {
        NavigationSuiteType.NavigationRail
    } else {
        NavigationSuiteType.NavigationDrawer
    }
}