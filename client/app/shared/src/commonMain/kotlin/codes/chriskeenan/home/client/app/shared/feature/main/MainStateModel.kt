package codes.chriskeenan.home.client.app.shared.feature.main

import androidx.compose.runtime.Immutable

@Immutable
internal data class MainStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)