package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable

@Composable
public actual fun NavigationSuiteScaffoldDefaults.default(): NavigationSuiteType {
    val adaptiveInfo = currentWindowAdaptiveInfo()

    return calculateFromAdaptiveInfo(adaptiveInfo)
}
