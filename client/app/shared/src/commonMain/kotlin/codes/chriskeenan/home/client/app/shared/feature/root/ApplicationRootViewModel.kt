package codes.chriskeenan.home.client.app.shared.feature.root

import codes.chriskeenan.home.client.app.shared.navigation.NavigationItemProvider
import codes.chriskeenan.home.client.app.shared.theme.ThemePreference
import codes.chriskeenan.home.client.app.shared.util.ThemeSettings
import com.kodetools.statex.viewmodel.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import me.tatarka.inject.annotations.Inject

internal class ApplicationRootViewModel internal constructor(
    private val navigationItemProvider: NavigationItemProvider,
    private val themeSettings: ThemeSettings
) : ViewModel<ApplicationRootStateModel>(
    initialStateValue = ApplicationRootStateModel(),
) {

    override fun uiStateUpstreamFlow(): Flow<ApplicationRootStateModel> =
        combine(
            navigationItemProvider.get(),
            themeSettings.themePreference.flow()
                .onStart { emit(themeSettings.themePreference.get()) },
        ) { navigationItems, themePreference ->
            uiState.current.value.copy(
                navigationItems = navigationItems,
                themePreference = themePreference ?: ThemePreference.System,
            )
        }

    class Factory @Inject constructor(
        private val navigationItemProvider: NavigationItemProvider,
        private val themeSettings: ThemeSettings
    ) {
        fun create(): ApplicationRootViewModel = ApplicationRootViewModel(
            navigationItemProvider = navigationItemProvider,
            themeSettings = themeSettings,
        )
    }
}