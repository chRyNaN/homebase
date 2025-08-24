package codes.chriskeenan.home.client.app.shared.feature.auth.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "OtpCodeForm - Light", showBackground = true)
@Preview(name = "OtpCodeForm - Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun OtpCodeFormPreview() {
    HomeTheme {
        OtpCodeForm(
            code = codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel(""),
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
