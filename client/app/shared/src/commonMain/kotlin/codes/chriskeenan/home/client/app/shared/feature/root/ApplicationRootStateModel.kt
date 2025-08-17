package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Immutable

@Immutable
internal data class ApplicationRootStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)