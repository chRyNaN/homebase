package codes.chriskeenan.home.client.app.shared.feature.settings

import androidx.compose.runtime.Immutable

@Immutable
internal data class SettingsStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)