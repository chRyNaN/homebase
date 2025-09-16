package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.create

import androidx.compose.runtime.Immutable

@Immutable
internal data class CreateStickyNoteStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)