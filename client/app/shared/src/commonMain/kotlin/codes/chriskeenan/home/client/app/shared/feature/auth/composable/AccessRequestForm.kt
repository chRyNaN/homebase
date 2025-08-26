package codes.chriskeenan.home.client.app.shared.feature.auth.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequestStatus
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.theme.ambientBrandBackground
import codes.chriskeenan.home.client.app.shared.theme.isInDarkTheme
import codes.chriskeenan.home.client.app.shared.ui.component.GradientButton
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.auth_access_action_refresh
import home.client.app.shared.generated.resources.auth_access_action_request
import home.client.app.shared.generated.resources.auth_access_action_requesting
import home.client.app.shared.generated.resources.auth_access_action_try_again
import home.client.app.shared.generated.resources.auth_access_label_message_optional
import home.client.app.shared.generated.resources.auth_access_subtitle_denied
import home.client.app.shared.generated.resources.auth_access_subtitle_pending
import home.client.app.shared.generated.resources.auth_access_subtitle_request
import home.client.app.shared.generated.resources.auth_access_title_denied
import home.client.app.shared.generated.resources.auth_access_title_pending
import home.client.app.shared.generated.resources.auth_access_title_request
import org.jetbrains.compose.resources.stringResource

/**
 * Access Request screen for users who were not explicitly invited by an admin.
 *
 * Stateless: caller owns status and actions. This composable only renders UI.
 */
@Composable
public fun AccessRequestForm(
    status: NetworkUserAccessRequestStatus?,
    onRequestAccess: () -> Unit,
    onRefresh: () -> Unit,
    note: TextFieldStateModel,
    onNoteChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    isActionEnabled: Boolean = true,
    // Optional overrides; if null, defaults will be selected based on [status]
    title: String? = null,
    subtitle: String? = null,
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)

    // Resolve default title/subtitle based on state
    val defaultTitle = when (status) {
        null -> stringResource(Res.string.auth_access_title_request)
        NetworkUserAccessRequestStatus.PENDING -> stringResource(Res.string.auth_access_title_pending)
        NetworkUserAccessRequestStatus.APPROVED -> stringResource(Res.string.auth_access_title_pending) // transient; likely navigated away
        NetworkUserAccessRequestStatus.DENIED -> stringResource(Res.string.auth_access_title_denied)
        else -> ""
    }
    val defaultSubtitle = when (status) {
        null -> stringResource(Res.string.auth_access_subtitle_request)
        NetworkUserAccessRequestStatus.PENDING -> stringResource(Res.string.auth_access_subtitle_pending)
        NetworkUserAccessRequestStatus.APPROVED -> stringResource(Res.string.auth_access_subtitle_pending)
        NetworkUserAccessRequestStatus.DENIED -> stringResource(Res.string.auth_access_subtitle_denied)
        else -> ""
    }

    Box(
        modifier = modifier
            .background(cs.background)
            .ambientBrandBackground(darkTheme = HomeTheme.isInDarkTheme()),
        contentAlignment = Alignment.Center
    ) {
        val scroll = rememberScrollState()

        AnimatedVisibility(
            visible = true,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 10 }),
            exit = fadeOut()
        ) {
            Card(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 24.dp)
                    .widthIn(max = 560.dp)
                    .clip(shape),
                colors = CardDefaults.cardColors(
                    containerColor = cs.surface,
                    contentColor = cs.onSurface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                shape = shape,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 22.dp)
                        .verticalScroll(scroll),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = title ?: defaultTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        color = cs.onSurface,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = subtitle ?: defaultSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(20.dp))

                    when (status) {
                        null -> {
                            // Not requested yet: optional note field + request button
                            OutlinedTextField(
                                modifier = Modifier.fillMaxWidth(),
                                value = note.value,
                                onValueChange = onNoteChange,
                                label = { Text(stringResource(Res.string.auth_access_label_message_optional)) },
                                enabled = isActionEnabled && !isLoading,
                                supportingText = note.supporting?.let { supportingText ->
                                    @Composable { Text(supportingText) }
                                },
                                isError = note.isError,
                                singleLine = false,
                                minLines = 2,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(onDone = { if (isActionEnabled && !isLoading) onRequestAccess() })
                            )

                            Spacer(Modifier.height(12.dp))

                            GradientButton(
                                onClick = onRequestAccess,
                                enabled = isActionEnabled && !isLoading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Text(
                                    text = if (isLoading)
                                        stringResource(Res.string.auth_access_action_requesting)
                                    else stringResource(Res.string.auth_access_action_request)
                                )
                            }
                        }

                        NetworkUserAccessRequestStatus.PENDING, NetworkUserAccessRequestStatus.APPROVED -> {
                            // Pending state: allow user to refresh status
                            GradientButton(
                                onClick = onRefresh,
                                enabled = isActionEnabled && !isLoading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Text(text = stringResource(Res.string.auth_access_action_refresh))
                            }
                        }

                        NetworkUserAccessRequestStatus.DENIED -> {
                            // Denied: allow re-request/try again with optional note
                            OutlinedTextField(
                                modifier = Modifier.fillMaxWidth(),
                                value = note.value,
                                onValueChange = onNoteChange,
                                label = { Text(stringResource(Res.string.auth_access_label_message_optional)) },
                                enabled = isActionEnabled && !isLoading,
                                supportingText = note.supporting?.let { supportingText ->
                                    @Composable { Text(supportingText) }
                                },
                                isError = note.isError,
                                singleLine = false,
                                minLines = 2,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(onDone = { if (isActionEnabled && !isLoading) onRequestAccess() })
                            )

                            Spacer(Modifier.height(12.dp))

                            GradientButton(
                                onClick = onRequestAccess,
                                enabled = isActionEnabled && !isLoading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Text(text = stringResource(Res.string.auth_access_action_try_again))
                            }
                        }

                        else -> {}
                    }

                    Spacer(Modifier.height(4.dp))

                    // Reserved space for helper/validation messages from caller
                    Text(
                        text = "",
                        style = MaterialTheme.typography.bodySmall,
                        color = cs.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
