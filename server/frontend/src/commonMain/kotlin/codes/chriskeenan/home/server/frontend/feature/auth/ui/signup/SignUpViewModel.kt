package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class SignUpViewModel internal constructor() : ViewModel<SignUpStateModel>(
    initialStateValue = SignUpStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): SignUpViewModel = SignUpViewModel()
    }
}