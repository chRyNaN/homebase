package codes.chriskeenan.home.client.app.shared.feature.scanning

import androidx.compose.runtime.Immutable

@Immutable
internal data class ScanningStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)