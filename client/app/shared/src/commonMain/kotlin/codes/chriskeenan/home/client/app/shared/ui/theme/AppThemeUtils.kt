package codes.chriskeenan.home.client.app.shared.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import codes.chriskeenan.home.client.core.ui.theme.ThemePreference
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.SettingsBrightness
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.theme_preference_dark
import home.client.app.shared.generated.resources.theme_preference_light
import home.client.app.shared.generated.resources.theme_preference_system
import org.jetbrains.compose.resources.stringResource

public val ThemePreference.title: String
    @Composable
    get() = when (this) {
        ThemePreference.Dark -> stringResource(Res.string.theme_preference_dark)
        ThemePreference.Light -> stringResource(Res.string.theme_preference_light)
        ThemePreference.System -> stringResource(Res.string.theme_preference_system)
    }

public val ThemePreference.icon: ImageVector
    get() = when (this) {
        ThemePreference.Dark -> Icons.Default.DarkMode
        ThemePreference.Light -> Icons.Default.LightMode
        ThemePreference.System -> Icons.Default.SettingsBrightness
    }