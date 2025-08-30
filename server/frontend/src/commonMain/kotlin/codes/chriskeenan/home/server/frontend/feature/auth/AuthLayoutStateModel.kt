package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.server.frontend.feature.auth.data.network.model.NetworkUserAccessRequestStatus

@Immutable
internal sealed interface AuthLayoutStateModel {
    @Immutable
    data class SignIn(
        val identifier: TextFieldStateModel = TextFieldStateModel(),
        val isPasskeyAvailable: Boolean = true,
        val isLoadingPasskey: Boolean = false,
        val isLoadingSendCode: Boolean = false,
        val isSendCodeEnabled: Boolean = true,
    ) : AuthLayoutStateModel

    @Immutable
    data class SignUp(
        val email: TextFieldStateModel = TextFieldStateModel(),
        val username: TextFieldStateModel = TextFieldStateModel(),
        val displayName: TextFieldStateModel = TextFieldStateModel(),
        val isLoading: Boolean = false,
        val isSignUpEnabled: Boolean = true,
    ) : AuthLayoutStateModel

    @Immutable
    data class OtpVerify(
        val code: TextFieldStateModel = TextFieldStateModel(),
        val isLoading: Boolean = false,
        val isSubmitEnabled: Boolean = true,
    ) : AuthLayoutStateModel

    @Immutable
    data class AccessRequest(
        val status: NetworkUserAccessRequestStatus? = null,
        val note: TextFieldStateModel = TextFieldStateModel(),
        val isLoading: Boolean = false,
        val isActionEnabled: Boolean = true,
    ) : AuthLayoutStateModel
}