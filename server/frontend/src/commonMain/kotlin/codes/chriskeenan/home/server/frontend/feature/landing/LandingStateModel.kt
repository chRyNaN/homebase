package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.runtime.Immutable

@Immutable
internal data class LandingStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)