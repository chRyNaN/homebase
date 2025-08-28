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
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListBoard
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListColumn
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListStyle
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListMember
import codes.chriskeenan.home.client.app.shared.api.text.AnnotatedText
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import kotlinx.datetime.Clock

private fun sampleBoard(
    id: String,
    title: String,
    description: String?,
    style: NetworkListStyle,
    columns: Int,
    members: Int,
): NetworkListBoard = NetworkListBoard(
    id = id,
    title = title,
    description = AnnotatedText(text = description ?: ""),
    style = style,
    icon = null,
    columns = (1..columns).map { idx ->
        NetworkListColumn(
            id = "col-$idx",
            boardId = id,
            name = "Col $idx",
            orderKey = "$idx~",
        )
    },
    ownerUserId = null,
    members = (1..members).map { NetworkListMember(userId = "u$it") },
    created = Clock.System.now(),
    updated = Clock.System.now(),
)

@Preview(name = "Boards • Light", showBackground = true, widthDp = 420)
@Preview(
    name = "Boards • Dark",
    showBackground = true,
    widthDp = 420,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ListBoardListItemPreview() {
    HomeTheme {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ListBoardListItem(
                    board = sampleBoard(
                        id = "b1",
                        title = "Groceries",
                        description = "Weekly shopping list",
                        style = NetworkListStyle.SHOPPING,
                        columns = 1,
                        members = 3,
                    ),
                    onClick = {},
                )
                ListBoardListItem(
                    board = sampleBoard(
                        id = "b2",
                        title = "Home Renovation",
                        description = "Track tasks across phases",
                        style = NetworkListStyle.KANBAN,
                        columns = 4,
                        members = 5,
                    ),
                    modifier = Modifier.padding(top = 12.dp),
                    onClick = {},
                )
                ListBoardListItem(
                    board = sampleBoard(
                        id = "b3",
                        title = "Daily Tasks",
                        description = null,
                        style = NetworkListStyle.CHECKLIST,
                        columns = 1,
                        members = 1,
                    ),
                    modifier = Modifier.padding(top = 12.dp),
                    onClick = {},
                )
            }
        }
    }
}
