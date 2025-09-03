package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.runtime.Immutable

@Immutable
internal data class SignInStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)