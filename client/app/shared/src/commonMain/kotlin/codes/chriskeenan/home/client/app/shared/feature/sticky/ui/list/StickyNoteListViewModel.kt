package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.list

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class StickyNoteListViewModel internal constructor() : ViewModel<StickyNoteListStateModel>(
    initialStateValue = StickyNoteListStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): StickyNoteListViewModel = StickyNoteListViewModel()
    }
}