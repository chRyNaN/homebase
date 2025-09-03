package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class VerifyViewModel internal constructor() : ViewModel<VerifyStateModel>(
    initialStateValue = VerifyStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): VerifyViewModel = VerifyViewModel()
    }
}