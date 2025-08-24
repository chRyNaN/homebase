package codes.chriskeenan.home.client.app.shared.feature.auth

import androidx.compose.runtime.Immutable

@Immutable
internal data class AuthStateModel(
    val isLoading: Boolean = false,
    val layout: AuthLayoutStateModel = AuthLayoutStateModel.SignIn(),
    val errorMessage: String? = null
)