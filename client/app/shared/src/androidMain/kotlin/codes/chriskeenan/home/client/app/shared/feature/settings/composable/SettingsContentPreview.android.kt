package codes.chriskeenan.home.client.app.shared.feature.settings.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.theme.ThemePreference

@Preview(name = "Settings - Light", showBackground = true)
@Preview(name = "Settings - Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SettingsContentPreview() {
    HomeTheme {
        SettingsContent(
            home = SettingsHomeSummary(
                homeName = "My Home",
                subtitle = "home.example.com",
                membersSummary = "12 members",
                leadingIcon = Icons.Filled.Home
            ),
            theme = ThemePreference.System,
            onOpenHomeDetails = {},
            onThemeChange = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}