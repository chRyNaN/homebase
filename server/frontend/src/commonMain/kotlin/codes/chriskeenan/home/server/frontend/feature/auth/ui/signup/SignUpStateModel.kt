package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

import androidx.compose.runtime.Immutable

@Immutable
internal data class SignUpStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)