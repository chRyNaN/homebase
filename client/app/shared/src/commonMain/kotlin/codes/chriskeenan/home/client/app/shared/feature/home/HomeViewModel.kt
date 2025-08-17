package codes.chriskeenan.home.client.app.shared.feature.home

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class HomeViewModel internal constructor() : ViewModel<HomeStateModel>(
    initialStateValue = HomeStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): HomeViewModel = HomeViewModel()
    }
}