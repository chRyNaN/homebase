package codes.chriskeenan.home.client.app.shared.feature.list.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListStyle
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "Create List • Light", showBackground = true, widthDp = 420)
@Preview(
    name = "Create List • Dark",
    showBackground = true,
    widthDp = 420,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ListBoardCreateFormPreview() {
    HomeTheme {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Default empty state using convenience overload
                ListBoardCreateForm(onSubmit = {})

                // Pre-filled example using hoisted/stateful API
                ListBoardCreateForm(
                    state = ListBoardCreateState(
                        title = "Home Renovation",
                        description = "Track renovation tasks and materials.",
                        icon = "https://example.com/icon.png",
                        uri = "https://example.com/board/renovation",
                        style = NetworkListStyle.KANBAN,
                        loading = false,
                    ),
                    onStateChange = {},
                    onSubmit = {},
                    modifier = Modifier.padding(top = 24.dp)
                )

                // Loading state demonstration
                ListBoardCreateForm(
                    state = ListBoardCreateState(
                        title = "Groceries",
                        description = "Weekly shopping list",
                        style = NetworkListStyle.SHOPPING,
                        loading = true,
                    ),
                    onStateChange = {},
                    onSubmit = {},
                    modifier = Modifier.padding(top = 24.dp)
                )
            }
        }
    }
}
