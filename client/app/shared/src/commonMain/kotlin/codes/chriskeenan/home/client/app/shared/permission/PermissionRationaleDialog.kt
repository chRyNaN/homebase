package codes.chriskeenan.home.client.app.shared.permission

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.permission_rationale_action_confirm_allow
import home.client.app.shared.generated.resources.permission_rationale_action_confirm_open_settings
import home.client.app.shared.generated.resources.permission_rationale_action_dismiss
import home.client.app.shared.generated.resources.permission_rationale_settings_label
import home.client.app.shared.generated.resources.permission_rationale_settings_label_denied
import org.jetbrains.compose.resources.stringResource

/**
 * A reusable permission rationale dialog.
 *
 * - When permanentlyDenied = false, primary action requests the permission.
 * - When permanentlyDenied = true, primary action opens app settings.
 */
@Composable
public fun PermissionRationaleDialog(
    title: String,
    message: String,
    permanentlyDenied: Boolean,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    icon: Painter? = null,
    tips: List<String> = emptyList(),
    confirmLabel: String = stringResource(
        if (permanentlyDenied) {
            Res.string.permission_rationale_action_confirm_open_settings
        } else {
            Res.string.permission_rationale_action_confirm_allow
        }
    ),
    dismissLabel: String = stringResource(Res.string.permission_rationale_action_dismiss),
    settingsLabel: String = stringResource(
        if (permanentlyDenied) {
            Res.string.permission_rationale_settings_label_denied
        } else {
            Res.string.permission_rationale_settings_label
        }
    ),
    properties: DialogProperties = DialogProperties(
        dismissOnBackPress = true,
        dismissOnClickOutside = true,
    )
) {
    AlertDialog(
        modifier = modifier,
        properties = properties,
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onConfirm
            ) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(dismissLabel)
            }
        },
        icon = icon?.let { painter ->
            {
                androidx.compose.foundation.Image(
                    painter = painter,
                    contentDescription = null
                )
            }
        },
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium
                )

                if (tips.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        tips.forEach { tip ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "•",
                                    style = LocalTextStyle.current,
                                    modifier = Modifier
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = tip,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

                Text(
                    text = settingsLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Start
                )
            }
        },
    )
}
