package codes.chriskeenan.home.client.app.shared.feature.member.detail.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Warning

@Immutable
internal data class MemberDetailData(
    val id: String,
    val displayName: String,
    val username: String?,
    val isYou: Boolean,
    val isAdminViewing: Boolean,
    val avatar: Painter?,
    val banner: Painter?,
    val bio: String?,
    val email: String?,
    val lastActive: String?,
    val joined: String?,
    val roles: List<String> = emptyList(),
    val permissions: List<PermissionItem> = emptyList(),
    val tempAccess: String? = null,
)

@Immutable
internal data class PermissionItem(
    val key: String,
    val label: String,
    val enabled: Boolean,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MemberDetailContent(
    data: MemberDetailData,
    modifier: Modifier = Modifier,
    // actions
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onRevokeAccess: () -> Unit,
    onTogglePermission: (permissionKey: String, newValue: Boolean) -> Unit,
    onChangeRole: (role: String) -> Unit,
    contentMaxWidth: Dp = 900.dp,
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(20.dp)

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(if (data.isYou) "Your profile" else data.displayName) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                if (data.isYou) {
                    IconButton(onClick = onEditProfile) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit profile")
                    }
                }
            }
        )

        val scroll = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scroll),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header with banner and overlayed avatar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.surfaceVariant)
            ) {
                if (data.banner != null) {
                    Image(
                        painter = data.banner,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2.6f)
                    )
                    // gradient overlay for readability
                    Box(
                        Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, cs.surface.copy(alpha = 0.7f)),
                                    startY = 0f,
                                    endY = 600f
                                )
                            )
                    )
                } else {
                    // Decorative gradient when no banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2.6f)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(cs.primary.copy(alpha = 0.35f), cs.secondary.copy(alpha = 0.35f))
                                )
                            )
                    )
                }

                // Avatar
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {
                    val avatarModifier = Modifier
                        .size(96.dp)
                        .shadow(elevation = 12.dp, shape = CircleShape, clip = false)
                        .clip(CircleShape)
                    if (data.avatar != null) {
                        Image(
                            painter = data.avatar,
                            contentDescription = "Avatar",
                            contentScale = ContentScale.Crop,
                            modifier = avatarModifier
                        )
                    } else {
                        Surface(
                            color = cs.surface,
                            shape = CircleShape,
                            modifier = avatarModifier
                        ) {}
                    }
                }
            }

            // Name + username + you badge
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .padding(horizontal = 20.dp)
                    .width(contentMaxWidth)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = data.displayName,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                    if (data.isYou) {
                        Spacer(Modifier.width(8.dp))
                        YouPill()
                    }
                }
                data.username?.let {
                    Spacer(Modifier.height(2.dp))
                    Text(text = "@${it}", color = cs.onSurfaceVariant)
                }
            }

            Spacer(Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .width(contentMaxWidth),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // About
                data.bio?.takeIf { it.isNotBlank() }?.let { bio ->
                    InfoCard(title = "About") {
                        Text(bio)
                    }
                }

                // Contact / Activity
                InfoCard(title = "Info") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        data.email?.let { Text("Email: $it", color = cs.onSurfaceVariant) }
                        data.lastActive?.let { Text("Last active: $it", color = cs.onSurfaceVariant) }
                        data.joined?.let { Text("Joined: $it", color = cs.onSurfaceVariant) }
                        data.tempAccess?.let { Text("Temporary access: $it", color = cs.onSurfaceVariant) }
                    }
                }

                // Roles
                if (data.roles.isNotEmpty()) {
                    InfoCard(title = "Roles") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            data.roles.forEach { role ->
                                ElevatedFilterChip(
                                    selected = false,
                                    onClick = { onChangeRole(role) },
                                    label = { Text(role) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.Security,
                                            contentDescription = null,
                                            tint = cs.primary
                                        )
                                    },
                                    colors = FilterChipDefaults.elevatedFilterChipColors()
                                )
                            }
                        }
                    }
                }

                // Permissions (admin only)
                if (data.isAdminViewing && data.permissions.isNotEmpty()) {
                    InfoCard(title = "Permissions") {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            data.permissions.forEach { perm ->
                                PermissionRow(
                                    item = perm,
                                    onToggle = { onTogglePermission(perm.key, !perm.enabled) }
                                )
                            }
                        }
                    }
                }

                // Danger zone (admin only)
                if (data.isAdminViewing) {
                    ElevatedCard(
                        colors = CardDefaults.elevatedCardColors(containerColor = cs.errorContainer),
                        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = null,
                                tint = cs.onErrorContainer
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(text = "Danger zone", color = cs.onErrorContainer, fontWeight = FontWeight.SemiBold)
                                Text(text = "Revoke access for this member.", color = cs.onErrorContainer.copy(alpha = 0.9f))
                            }
                            OutlinedButton(onClick = onRevokeAccess, border = null) {
                                Text("Revoke")
                            }
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun YouPill() {
    val cs = MaterialTheme.colorScheme
    Surface(
        color = cs.primary.copy(alpha = 0.12f),
        shape = RoundedCornerShape(50),
    ) {
        Text(
            text = "You",
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            color = cs.primary,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
private fun InfoCard(title: String, content: @Composable () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun PermissionRow(item: PermissionItem, onToggle: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(item.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
            val stateText = if (item.enabled) "Allowed" else "Denied"
            Text(stateText, color = cs.onSurfaceVariant, fontSize = 12.sp)
        }
        Spacer(Modifier.width(8.dp))
        OutlinedButton(onClick = onToggle) {
            Text(if (item.enabled) "Disable" else "Enable")
        }
    }
}
