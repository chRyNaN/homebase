package codes.chriskeenan.home.client.app.shared.feature.member.detail.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "MemberDetail - You (Light)", showBackground = true)
@Preview(name = "MemberDetail - You (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MemberDetailContentPreview_You() {
    HomeTheme {
        MemberDetailContent(
            data = MemberDetailData(
                id = "me",
                displayName = "Alice Johnson",
                username = "alice",
                isYou = true,
                isAdminViewing = false,
                avatar = null,
                banner = null,
                bio = "Design enthusiast. Loves home automation and coffee.",
                email = "alice@example.com",
                lastActive = "Active now",
                joined = "Jan 5, 2024",
                roles = listOf("Member"),
                permissions = emptyList(),
                tempAccess = null,
            ),
            onBack = {},
            onEditProfile = {},
            onRevokeAccess = {},
            onTogglePermission = { _, _ -> },
            onChangeRole = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Preview(name = "MemberDetail - Admin (Light)", showBackground = true)
@Preview(name = "MemberDetail - Admin (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MemberDetailContentPreview_Admin() {
    HomeTheme {
        MemberDetailContent(
            data = MemberDetailData(
                id = "user-2",
                displayName = "Bob Smith",
                username = "bob",
                isYou = false,
                isAdminViewing = true,
                avatar = null,
                banner = null,
                bio = "Remote worker. Occasional guest administrator.",
                email = "bob@example.com",
                lastActive = "Active 2h ago",
                joined = "Feb 14, 2023",
                roles = listOf("Admin", "Editor"),
                permissions = listOf(
                    PermissionItem(key = "door.unlock", label = "Unlock doors", enabled = true),
                    PermissionItem(key = "garage.open", label = "Open garage", enabled = false),
                    PermissionItem(key = "camera.view", label = "View cameras", enabled = true),
                ),
                tempAccess = "Guest until Sep 20, 2025",
            ),
            onBack = {},
            onEditProfile = {},
            onRevokeAccess = {},
            onTogglePermission = { _, _ -> },
            onChangeRole = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}
