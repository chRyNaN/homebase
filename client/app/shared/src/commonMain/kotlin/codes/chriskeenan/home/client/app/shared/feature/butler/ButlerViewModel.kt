package codes.chriskeenan.home.client.app.shared.feature.butler

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class ButlerViewModel internal constructor() : ViewModel<ButlerStateModel>(
    initialStateValue = ButlerStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): ButlerViewModel = ButlerViewModel()
    }
}