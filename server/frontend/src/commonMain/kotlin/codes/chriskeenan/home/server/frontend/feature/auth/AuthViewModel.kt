package codes.chriskeenan.home.server.frontend.feature.auth

import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class AuthViewModel internal constructor() : ViewModel<AuthStateModel>(
    initialStateValue = AuthStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): AuthViewModel = AuthViewModel()
    }
}