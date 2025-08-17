package codes.chriskeenan.home.client.app.shared.feature.home

import androidx.compose.runtime.Immutable

@Immutable
internal data class HomeStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)