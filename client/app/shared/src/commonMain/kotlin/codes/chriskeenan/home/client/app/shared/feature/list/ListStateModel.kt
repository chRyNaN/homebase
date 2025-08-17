package codes.chriskeenan.home.client.app.shared.feature.list

import androidx.compose.runtime.Immutable

@Immutable
internal data class ListStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)