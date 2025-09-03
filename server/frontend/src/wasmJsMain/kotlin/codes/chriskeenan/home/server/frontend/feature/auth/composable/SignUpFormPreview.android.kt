package codes.chriskeenan.home.server.frontend.feature.auth.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.core.ui.theme.HomeTheme
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.core.ui.tooling.Preview
import codes.chriskeenan.home.server.frontend.feature.auth.ui.signup.composable.SignUpForm

@Preview
@Composable
private fun SignUpFormPreview() {
    HomeTheme {
        SignUpForm(
            email = TextFieldStateModel(""),
            username = TextFieldStateModel(""),
            displayName = TextFieldStateModel(""),
            onEmailChange = {},
            onUsernameChange = {},
            onDisplayNameChange = {},
            onSignUp = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isSignUpEnabled = true,
            title = "Create your account",
            subtitle = "Sign up with your email. We'll set up passkeys later."
        )
    }
}