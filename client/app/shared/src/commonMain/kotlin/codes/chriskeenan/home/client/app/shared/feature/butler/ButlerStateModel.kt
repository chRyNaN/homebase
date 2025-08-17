package codes.chriskeenan.home.client.app.shared.feature.butler

import androidx.compose.runtime.Immutable

@Immutable
internal data class ButlerStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)