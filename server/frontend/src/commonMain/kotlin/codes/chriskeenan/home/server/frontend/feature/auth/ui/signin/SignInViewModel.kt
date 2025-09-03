package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.viewModelScope
import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Inject

internal class SignInViewModel internal constructor() : ViewModel<SignInStateModel>(
    initialStateValue = SignInStateModel()
) {

    fun updateIdentifier(value: TextFieldValue) {
        viewModelScope.launch {
            val errorMessage = when {
                value.text.isBlank() -> "Identifier cannot be blank"
                else -> null
            }

            uiState.mutable.update { current ->
                current.copy(
                    identifier = current.identifier.copy(
                        value = value,
                        supporting = errorMessage,
                        isError = errorMessage != null,
                        isTouched = true,
                    )
                )
            }
        }
    }

    class Factory @Inject constructor() {
        fun create(): SignInViewModel = SignInViewModel()
    }
}