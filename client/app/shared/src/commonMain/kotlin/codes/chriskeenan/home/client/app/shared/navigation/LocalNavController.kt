package codes.chriskeenan.home.client.app.shared.navigation

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController

public val LocalNavController: ProvidableCompositionLocal<NavHostController> =
    staticCompositionLocalOf { error("No NavController was provided.") }