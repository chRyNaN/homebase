package codes.chriskeenan.home.client.app.shared.feature.member.list.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "MemberList - Populated (Light)", showBackground = true)
@Preview(name = "MemberList - Populated (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MemberListContentPreview_Populated() {
    HomeTheme {
        MemberListScreenContent(
            data = sampleMemberListData(),
            onMemberClick = {},
            onInviteByEmail = {},
            onApproveRequest = {},
            onDenyRequest = {},
            onRevokeInvitation = {},
            modifier = Modifier.fillMaxSize(),
            title = "Members",
        )
    }
}

@Preview(name = "MemberList - Empty (Light)", showBackground = true)
@Preview(name = "MemberList - Empty (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MemberListContentPreview_Empty() {
    HomeTheme {
        MemberListScreenContent(
            data = MemberListData(),
            onMemberClick = {},
            onInviteByEmail = {},
            onApproveRequest = {},
            onDenyRequest = {},
            onRevokeInvitation = {},
            modifier = Modifier.fillMaxSize(),
            title = "Members",
        )
    }
}

private fun sampleMemberListData(): MemberListData {
    val members = listOf(
        MemberSummary(
            id = "1",
            displayName = "Alice Johnson",
            username = "alice",
            lastActive = "Active now"
        ),
        MemberSummary(
            id = "2",
            displayName = "Bob Smith",
            username = "bob",
            lastActive = "Active 2h ago"
        ),
        MemberSummary(
            id = "3",
            displayName = "Charlie Nguyen",
            username = "charlie",
            lastActive = "Active yesterday"
        ),
    )

    val requests = listOf(
        PendingRequest(
            member = MemberSummary(
                id = "4",
                displayName = "Dana White",
                username = "dana"
            ), requestedAgo = "2d ago"
        ),
        PendingRequest(
            member = MemberSummary(
                id = "5",
                displayName = "Evan Green",
                username = "evan"
            ), requestedAgo = "3h ago"
        ),
    )

    val invitations = listOf(
        SentInvitation(
            id = "inv-1",
            email = "guest1@example.com",
            sentAgo = "5d ago"
        ),
        SentInvitation(
            id = "inv-2",
            email = "friend@example.com",
            sentAgo = "1d ago"
        ),
    )

    val guests = listOf(
        GuestAccess(
            member = MemberSummary(
                id = "6",
                displayName = "Fiona Guest",
                username = "fiona"
            ), accessSummary = "Access until Sep 20, 2025"
        ),
    )

    return MemberListData(
        homeMembers = members,
        pendingRequests = requests,
        sentInvitations = invitations,
        guests = guests,
    )
}