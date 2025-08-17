package codes.chriskeenan.home.client.app.shared.feature.media

import androidx.compose.runtime.Immutable

@Immutable
internal data class MediaStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)