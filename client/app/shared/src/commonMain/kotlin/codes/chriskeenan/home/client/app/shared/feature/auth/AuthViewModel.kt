package codes.chriskeenan.home.client.app.shared.feature.auth

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class AuthViewModel internal constructor() : ViewModel<AuthStateModel>(
    initialStateValue = AuthStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): AuthViewModel = AuthViewModel()
    }
}