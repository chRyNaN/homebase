package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.create

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class CreateStickyNoteViewModel internal constructor() : ViewModel<CreateStickyNoteStateModel>(
    initialStateValue = CreateStickyNoteStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): CreateStickyNoteViewModel = CreateStickyNoteViewModel()
    }
}