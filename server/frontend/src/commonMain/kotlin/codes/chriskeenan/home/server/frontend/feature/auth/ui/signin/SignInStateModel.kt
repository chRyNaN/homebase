package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.core.ui.model.isValid

@Immutable
internal data class SignInStateModel(
    val identifier: TextFieldStateModel = TextFieldStateModel(),
    val isLoading: Boolean = false,
    val isSigningIn: Boolean = false,
    val errorMessage: String? = null
)

internal val SignInStateModel.isIdentifierEnabled: Boolean
    inline get() = !isLoading && !isSigningIn && identifier.isEnabled

internal val SignInStateModel.isSubmitEnabled: Boolean
    inline get() = !isLoading && !isSigningIn && identifier.isValid

internal val SignInStateModel.isNavigationEnabled: Boolean
    inline get() = !isLoading && !isSigningIn