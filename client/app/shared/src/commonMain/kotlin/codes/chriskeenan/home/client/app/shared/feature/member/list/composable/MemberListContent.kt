package codes.chriskeenan.home.client.app.shared.feature.member.list.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.graphics.painter.Painter
import org.jetbrains.compose.resources.stringResource
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.common_action_cancel
import home.client.app.shared.generated.resources.common_cd_approve
import home.client.app.shared.generated.resources.common_cd_deny
import home.client.app.shared.generated.resources.common_cd_revoke_invitation
import home.client.app.shared.generated.resources.member_list_action_invite
import home.client.app.shared.generated.resources.member_list_confirm_body_approve
import home.client.app.shared.generated.resources.member_list_confirm_body_deny
import home.client.app.shared.generated.resources.member_list_confirm_body_revoke
import home.client.app.shared.generated.resources.member_list_confirm_title_approve
import home.client.app.shared.generated.resources.member_list_confirm_title_deny
import home.client.app.shared.generated.resources.member_list_confirm_title_revoke
import home.client.app.shared.generated.resources.member_list_empty_action_invite_email
import home.client.app.shared.generated.resources.member_list_empty_subtitle
import home.client.app.shared.generated.resources.member_list_empty_title
import home.client.app.shared.generated.resources.member_list_invite_action_send
import home.client.app.shared.generated.resources.member_list_invite_body
import home.client.app.shared.generated.resources.member_list_invite_label_email
import home.client.app.shared.generated.resources.member_list_invite_title
import home.client.app.shared.generated.resources.member_list_invited_timestamp
import home.client.app.shared.generated.resources.member_list_section_guests
import home.client.app.shared.generated.resources.member_list_section_home_members
import home.client.app.shared.generated.resources.member_list_section_pending_requests
import home.client.app.shared.generated.resources.member_list_section_sent_invitations
import home.client.app.shared.generated.resources.member_list_title

/**
 * A self-contained, state-hoisted composable that displays a categorized list of members of a home server.
 *
 * The UI is designed to be simple, elegant, and responsive across mobile, desktop, and TV form factors.
 * This composable does not own business state; it hoists state via parameters and exposes callbacks
 * for user interactions (open details, invite by email, approve/deny requests).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MemberListScreenContent(
    // Data model (state is hoisted)
    data: MemberListData,

    // Action callbacks
    onMemberClick: (memberId: String) -> Unit,
    onInviteByEmail: (email: String) -> Unit,
    onApproveRequest: (memberId: String) -> Unit,
    onDenyRequest: (memberId: String) -> Unit,
    onRevokeInvitation: (invitationId: String) -> Unit,

    // Optional UI params
    modifier: Modifier = Modifier,
    title: String? = null,
    contentMaxWidth: Dp = 900.dp,
) {
    var showInviteDialog by remember { mutableStateOf(false) }
    var pendingAction by remember { mutableStateOf<PendingAction?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title ?: stringResource(Res.string.member_list_title)) },
                actions = {
                    TextButton(onClick = { showInviteDialog = true }) {
                        Text(stringResource(Res.string.member_list_action_invite))
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Center content with max width for desktop/TV comfort
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .wrapContentWidth(Alignment.CenterHorizontally)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = contentMaxWidth)
                        .align(Alignment.CenterHorizontally)
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 32.dp, top = 8.dp)
                    ) {
                        // Home Members
                        if (data.homeMembers.isNotEmpty()) {
                            item { SectionHeader(text = stringResource(Res.string.member_list_section_home_members)) }
                            items(data.homeMembers, key = { it.id }) { member ->
                                MemberRow(
                                    member = member,
                                    onClick = { onMemberClick(member.id) },
                                )
                            }
                        }

                        // Pending Requests
                        if (data.pendingRequests.isNotEmpty()) {
                            item { SectionHeader(text = stringResource(Res.string.member_list_section_pending_requests)) }
                            items(data.pendingRequests, key = { it.member.id }) { req ->
                                MemberRow(
                                    member = req.member,
                                    trailing = {
                                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(onClick = { pendingAction = PendingAction.Deny(req.member.id) }) {
                                                Icon(
                                                    imageVector = Icons.Filled.Close,
                                                    contentDescription = stringResource(Res.string.common_cd_deny),
                                                    tint = MaterialTheme.colorScheme.error
                                                )
                                            }
                                            IconButton(onClick = { pendingAction = PendingAction.Approve(req.member.id) }) {
                                                Icon(
                                                    imageVector = Icons.Filled.Check,
                                                    contentDescription = stringResource(Res.string.common_cd_approve),
                                                    tint = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                        }
                                    },
                                    onClick = { onMemberClick(req.member.id) },
                                )
                            }
                        }

                        // Sent Invitations
                        if (data.sentInvitations.isNotEmpty()) {
                            item { SectionHeader(text = stringResource(Res.string.member_list_section_sent_invitations)) }
                            items(data.sentInvitations, key = { it.id }) { invite ->
                                MemberRow(
                                    member = invite.asMemberStub(),
                                    trailing = {
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = stringResource(Res.string.member_list_invited_timestamp, invite.sentAgo ?: ""),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            IconButton(onClick = { pendingAction = PendingAction.RevokeInvitation(invite.id) }) {
                                                Icon(
                                                    imageVector = Icons.Filled.Cancel,
                                                    contentDescription = stringResource(Res.string.common_cd_revoke_invitation),
                                                    tint = MaterialTheme.colorScheme.error
                                                )
                                            }
                                        }
                                    },
                                    onClick = { /* No details for invite stubs by default */ },
                                )
                            }
                        }

                        // Guests / Temporary access
                        if (data.guests.isNotEmpty()) {
                            item { SectionHeader(text = stringResource(Res.string.member_list_section_guests)) }
                            items(data.guests, key = { it.member.id }) { guest ->
                                MemberRow(
                                    member = guest.member,
                                    subtitle = guest.accessSummary,
                                    onClick = { onMemberClick(guest.member.id) },
                                )
                            }
                        }

                        if (
                            data.homeMembers.isEmpty() &&
                            data.pendingRequests.isEmpty() &&
                            data.sentInvitations.isEmpty() &&
                            data.guests.isEmpty()
                        ) {
                            item { EmptyState(onInviteClick = { showInviteDialog = true }) }
                        }
                    }
                }
            }

            if (showInviteDialog) {
                InviteByEmailDialog(
                    onDismiss = { showInviteDialog = false },
                    onInvite = { email ->
                        showInviteDialog = false
                        onInviteByEmail(email)
                    }
                )
            }

            pendingAction?.let { action ->
                ConfirmActionDialog(
                    action = action,
                    onConfirm = { confirmedAction ->
                        when (confirmedAction) {
                            is PendingAction.Approve -> onApproveRequest(confirmedAction.memberId)
                            is PendingAction.Deny -> onDenyRequest(confirmedAction.memberId)
                            is PendingAction.RevokeInvitation -> onRevokeInvitation(confirmedAction.invitationId)
                        }
                        pendingAction = null
                    },
                    onDismiss = { pendingAction = null }
                )
            }
        }
    }
}

// Data models kept close to the composable for self-contained usage
@Immutable
internal data class MemberListData(
    val homeMembers: List<MemberSummary> = emptyList(),
    val pendingRequests: List<PendingRequest> = emptyList(),
    val sentInvitations: List<SentInvitation> = emptyList(),
    val guests: List<GuestAccess> = emptyList(),
)

@Immutable
internal data class MemberSummary(
    val id: String,
    val displayName: String,
    val username: String? = null,
    val photo: Painter? = null,
    val lastActive: String? = null,
)

@Immutable
internal data class PendingRequest(
    val member: MemberSummary,
    val requestedAgo: String? = null,
)

@Immutable
internal data class SentInvitation(
    val id: String,
    val email: String,
    val sentAgo: String? = null,
) {
    fun asMemberStub(): MemberSummary = MemberSummary(
        id = id,
        displayName = email,
        username = null,
        photo = null,
        lastActive = null,
    )
}

@Immutable
internal data class GuestAccess(
    val member: MemberSummary,
    val accessSummary: String, // e.g., "Access until Sep 20, 2025"
)

private sealed interface PendingAction {
    data class Approve(val memberId: String) : PendingAction
    data class Deny(val memberId: String) : PendingAction
    data class RevokeInvitation(val invitationId: String) : PendingAction
}

@Composable
private fun SectionHeader(text: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

@Composable
private fun EmptyState(onInviteClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(Res.string.member_list_empty_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = stringResource(Res.string.member_list_empty_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(onClick = onInviteClick) { Text(stringResource(Res.string.member_list_empty_action_invite_email)) }
    }
}

@Composable
private fun MemberRow(
    member: MemberSummary,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailing: @Composable (() -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val photo = member.photo
            if (photo != null) {
                Image(
                    painter = photo,
                    contentDescription = null,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Placeholder avatar circle with initials
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    val initials = remember(member.displayName) {
                        member.displayName.split(" ")
                            .mapNotNull { it.firstOrNull()?.uppercaseChar()?.toString() }
                            .take(2)
                            .joinToString("")
                    }
                    Text(
                        text = initials,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = member.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                val sub = subtitle ?: member.username?.let { "@$it" }
                if (sub != null) {
                    Text(
                        text = sub,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                member.lastActive?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp
                    )
                }
            }

            if (trailing != null) {
                Spacer(Modifier.width(8.dp))
                trailing()
            }
        }
    }
}

@Composable
private fun InviteByEmailDialog(
    onDismiss: () -> Unit,
    onInvite: (email: String) -> Unit,
) {
    var email by remember { mutableStateOf("") }
    val isValid = remember(email) { email.contains("@") && email.contains(".") && email.length >= 5 }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.member_list_invite_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(stringResource(Res.string.member_list_invite_body))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it.trim() },
                    label = { Text(stringResource(Res.string.member_list_invite_label_email)) },
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            Button(onClick = { onInvite(email) }, enabled = isValid) { Text(stringResource(Res.string.member_list_invite_action_send)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(Res.string.common_action_cancel)) }
        }
    )
}

@Composable
private fun ConfirmActionDialog(
    action: PendingAction,
    onConfirm: (PendingAction) -> Unit,
    onDismiss: () -> Unit,
) {
    val (title, body, confirmText) = when (action) {
        is PendingAction.Approve -> Triple(
            stringResource(Res.string.member_list_confirm_title_approve),
            stringResource(Res.string.member_list_confirm_body_approve),
            stringResource(Res.string.common_cd_approve)
        )
        is PendingAction.Deny -> Triple(
            stringResource(Res.string.member_list_confirm_title_deny),
            stringResource(Res.string.member_list_confirm_body_deny),
            stringResource(Res.string.common_cd_deny)
        )
        is PendingAction.RevokeInvitation -> Triple(
            stringResource(Res.string.member_list_confirm_title_revoke),
            stringResource(Res.string.member_list_confirm_body_revoke),
            stringResource(Res.string.common_cd_revoke_invitation)
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(body) },
        confirmButton = {
            Button(onClick = { onConfirm(action) }) { Text(confirmText) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
