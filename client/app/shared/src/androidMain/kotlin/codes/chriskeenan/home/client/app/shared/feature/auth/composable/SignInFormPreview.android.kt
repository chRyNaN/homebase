package codes.chriskeenan.home.client.app.shared.feature.auth.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel

@Preview(name = "SignInForm - Light", showBackground = true)
@Preview(name = "SignInForm - Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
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
