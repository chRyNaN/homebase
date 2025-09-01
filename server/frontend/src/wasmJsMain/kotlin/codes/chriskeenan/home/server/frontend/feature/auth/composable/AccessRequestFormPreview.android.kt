package codes.chriskeenan.home.server.frontend.feature.auth.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.core.ui.theme.HomeTheme
import codes.chriskeenan.home.client.core.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.core.ui.tooling.Preview
import codes.chriskeenan.home.server.frontend.feature.auth.data.network.model.NetworkUserAccessRequestStatus
import codes.chriskeenan.home.server.frontend.feature.auth.ui.AccessRequestForm

@Preview
@Composable
private fun AccessRequestFormPreview_Request() {
    HomeTheme {
        AccessRequestForm(
            status = null,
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

@Preview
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

@Preview
@Composable
private fun AccessRequestFormPreview_Denied() {
    HomeTheme {
        AccessRequestForm(
            status = NetworkUserAccessRequestStatus.DENIED,
            onRequestAccess = {},
            onRefresh = {},
            note = TextFieldStateModel("I rent the downstairs apartment; please grant access."),
            onNoteChange = {},
            modifier = Modifier.fillMaxSize(),
            isLoading = false,
            isActionEnabled = true,
        )
    }
}