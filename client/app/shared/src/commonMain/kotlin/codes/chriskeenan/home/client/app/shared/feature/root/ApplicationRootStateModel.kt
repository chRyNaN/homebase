package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.client.app.shared.navigation.NavigationItemStateModel
import codes.chriskeenan.home.client.app.shared.theme.ThemePreference

@Immutable
internal data class ApplicationRootStateModel(
    val themePreference: ThemePreference = ThemePreference.System,
    val navigationItems: List<NavigationItemStateModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)