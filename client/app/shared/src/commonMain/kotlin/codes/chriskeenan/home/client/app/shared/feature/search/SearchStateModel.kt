package codes.chriskeenan.home.client.app.shared.feature.search

import androidx.compose.runtime.Immutable

@Immutable
internal data class SearchStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)