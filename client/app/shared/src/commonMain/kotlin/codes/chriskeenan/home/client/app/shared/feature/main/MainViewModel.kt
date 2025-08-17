package codes.chriskeenan.home.client.app.shared.feature.main

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class MainViewModel internal constructor() : ViewModel<MainStateModel>(
    initialStateValue = MainStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): MainViewModel = MainViewModel()
    }
}