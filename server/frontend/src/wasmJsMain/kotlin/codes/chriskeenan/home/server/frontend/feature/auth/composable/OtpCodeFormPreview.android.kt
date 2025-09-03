package codes.chriskeenan.home.server.frontend.feature.auth.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.core.ui.theme.HomeTheme
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.core.ui.tooling.Preview
import codes.chriskeenan.home.server.frontend.feature.auth.ui.verify.composable.OtpCodeForm

@Preview
@Composable
private fun OtpCodeFormPreview() {
    HomeTheme {
        OtpCodeForm(
            code = TextFieldStateModel(""),
            onCodeChange = {},
            onSubmit = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isSubmitEnabled = true,
            title = "Verify your email",
            subtitle = "We sent a 6-digit code to your inbox."
        )
    }
}