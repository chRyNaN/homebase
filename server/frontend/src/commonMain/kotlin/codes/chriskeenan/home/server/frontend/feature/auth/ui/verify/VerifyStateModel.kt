package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

import androidx.compose.runtime.Immutable

@Immutable
internal data class VerifyStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)