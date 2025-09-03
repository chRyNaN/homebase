package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class SignInViewModel internal constructor() : ViewModel<SignInStateModel>(
    initialStateValue = SignInStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): SignInViewModel = SignInViewModel()
    }
}