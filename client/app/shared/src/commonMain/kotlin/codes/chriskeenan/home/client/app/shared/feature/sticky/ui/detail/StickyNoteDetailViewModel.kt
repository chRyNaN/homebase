package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.detail

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class StickyNoteDetailViewModel internal constructor() : ViewModel<StickyNoteDetailStateModel>(
    initialStateValue = StickyNoteDetailStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): StickyNoteDetailViewModel = StickyNoteDetailViewModel()
    }
}