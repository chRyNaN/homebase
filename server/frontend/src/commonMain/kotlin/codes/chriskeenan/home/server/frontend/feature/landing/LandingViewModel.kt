package codes.chriskeenan.home.server.frontend.feature.landing

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class LandingViewModel internal constructor() : ViewModel<LandingStateModel>(
    initialStateValue = LandingStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): LandingViewModel = LandingViewModel()
    }
}