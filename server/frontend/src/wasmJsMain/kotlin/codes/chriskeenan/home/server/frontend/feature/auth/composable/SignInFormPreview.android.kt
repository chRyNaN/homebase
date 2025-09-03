package codes.chriskeenan.home.server.frontend.feature.auth.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.core.ui.theme.HomeTheme
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.core.ui.tooling.Preview
import codes.chriskeenan.home.server.frontend.feature.auth.ui.signin.composable.SignInForm

@Preview
@Composable
private fun SignInFormPreview() {
    HomeTheme {
        SignInForm(
            identifier = TextFieldStateModel("alex@example.com"),
            onIdentifierChange = {},
            onUsePasskey = {},
            onSendCode = {},
            modifier = Modifier.fillMaxSize(),
            isPasskeyAvailable = true,
            isLoadingPasskey = false,
            isLoadingSendCode = false,
            isSendCodeEnabled = true,
        )
    }
}