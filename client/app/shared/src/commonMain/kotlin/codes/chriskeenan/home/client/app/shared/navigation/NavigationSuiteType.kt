package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable

@Composable
public expect fun NavigationSuiteScaffoldDefaults.default(): NavigationSuiteType
