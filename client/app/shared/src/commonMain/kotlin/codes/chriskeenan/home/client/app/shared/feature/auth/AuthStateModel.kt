package codes.chriskeenan.home.client.app.shared.feature.auth

import androidx.compose.runtime.Immutable

@Immutable
internal data class AuthStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)