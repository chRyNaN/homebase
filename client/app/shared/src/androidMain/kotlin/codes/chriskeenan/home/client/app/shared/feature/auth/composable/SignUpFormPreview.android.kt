package codes.chriskeenan.home.client.app.shared.feature.auth.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel

@Preview(name = "SignUpForm - Light", showBackground = true)
@Preview(name = "SignUpForm - Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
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
