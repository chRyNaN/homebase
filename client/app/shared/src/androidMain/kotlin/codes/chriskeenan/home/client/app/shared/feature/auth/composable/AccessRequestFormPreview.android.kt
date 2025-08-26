package codes.chriskeenan.home.client.app.shared.feature.auth.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequestStatus
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel

@Preview(name = "AccessRequestForm - Request (Light)", showBackground = true)
@Preview(name = "AccessRequestForm - Request (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AccessRequestFormPreview_Request() {
    HomeTheme {
        AccessRequestForm(
            status = null,
            onRequestAccess = {},
            onRefresh = {},
            note = codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel(""),
            onNoteChange = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isActionEnabled = true,
        )
    }
}

@Preview(name = "AccessRequestForm - Pending (Light)", showBackground = true)
@Preview(name = "AccessRequestForm - Pending (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AccessRequestFormPreview_Pending() {
    HomeTheme {
        AccessRequestForm(
            status = NetworkUserAccessRequestStatus.PENDING,
            onRequestAccess = {},
            onRefresh = {},
            note = TextFieldStateModel(""),
            onNoteChange = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isActionEnabled = true,
        )
    }
}

@Preview(name = "AccessRequestForm - Denied (Light)", showBackground = true)
@Preview(name = "AccessRequestForm - Denied (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AccessRequestFormPreview_Denied() {
    HomeTheme {
        AccessRequestForm(
            status = NetworkUserAccessRequestStatus.DENIED,
            onRequestAccess = {},
            onRefresh = {},
            note = codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel("I rent the downstairs apartment; please grant access."),
            onNoteChange = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isActionEnabled = true,
        )
    }
}
