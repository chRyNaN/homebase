package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.detail

import androidx.compose.runtime.Immutable

@Immutable
internal data class StickyNoteDetailStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)