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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.theme.ambientBrandBackground
import codes.chriskeenan.home.client.app.shared.theme.isInDarkTheme
import codes.chriskeenan.home.client.app.shared.ui.component.GradientButton
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.auth_signin_action_send_code
import home.client.app.shared.generated.resources.auth_signin_action_sending_code
import home.client.app.shared.generated.resources.auth_signin_action_use_passkey
import home.client.app.shared.generated.resources.auth_signin_action_using_passkey
import home.client.app.shared.generated.resources.auth_signin_label_identifier
import home.client.app.shared.generated.resources.auth_signin_placeholder_identifier
import home.client.app.shared.generated.resources.auth_signin_subtitle
import home.client.app.shared.generated.resources.auth_signin_title
import org.jetbrains.compose.resources.stringResource

/**
 * A self-contained Sign-In form composable.
 *
 * Stateless: caller provides the identifier state, and controls button enablement and loading flags.
 * Recommended: set passkey as the primary action and provide "send code" as a clear fallback.
 */
@Composable
public fun SignInForm(
    identifier: TextFieldStateModel,
    onIdentifierChange: (TextFieldValue) -> Unit,
    onUsePasskey: () -> Unit,
    onSendCode: () -> Unit,
    modifier: Modifier = Modifier,
    isPasskeyAvailable: Boolean = true,
    isLoadingPasskey: Boolean = false,
    isLoadingSendCode: Boolean = false,
    isSendCodeEnabled: Boolean = true,
    title: String = stringResource(Res.string.auth_signin_title),
    subtitle: String? = stringResource(Res.string.auth_signin_subtitle),
    toggleLinkLabel: String? = null,
    onToggleClick: (() -> Unit)? = null,
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier
            .background(cs.background)
            .ambientBrandBackground(darkTheme = HomeTheme.isInDarkTheme()),
        contentAlignment = Alignment.Center
    ) {
        // Optional toggle action (e.g., switch to Sign Up)
        if (!toggleLinkLabel.isNullOrBlank() && onToggleClick != null) {
            androidx.compose.material3.TextButton(
                onClick = onToggleClick,
                enabled = !(isLoadingPasskey || isLoadingSendCode),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                androidx.compose.material3.Text(text = toggleLinkLabel)
            }
        }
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
                    // Title
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = cs.onSurface,
                        textAlign = TextAlign.Center,
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    // Identifier: email or username
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = identifier.value,
                        onValueChange = onIdentifierChange,
                        leadingIcon = { Icon(Icons.Default.AlternateEmail, contentDescription = null) },
                        label = { Text(stringResource(Res.string.auth_signin_label_identifier)) },
                        placeholder = { Text(stringResource(Res.string.auth_signin_placeholder_identifier)) },
                        supportingText = identifier.supporting?.let { supportingText ->
                            @Composable { Text(supportingText) }
                        },
                        isError = identifier.isError,
                        singleLine = true,
                        enabled = !(isLoadingPasskey || isLoadingSendCode),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                if (isPasskeyAvailable && !isLoadingPasskey && !isLoadingSendCode) onUsePasskey()
                            }
                        )
                    )

                    Spacer(Modifier.height(20.dp))

                    // Primary: Use passkey
                    GradientButton(
                        onClick = onUsePasskey,
                        enabled = isPasskeyAvailable && !isLoadingPasskey && !isLoadingSendCode,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    ) {
                        Text(
                            text = if (isLoadingPasskey) stringResource(Res.string.auth_signin_action_using_passkey)
                            else stringResource(Res.string.auth_signin_action_use_passkey)
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    // Secondary: Send one-time code via email
                    OutlinedButton(
                        onClick = onSendCode,
                        enabled = isSendCodeEnabled && !isLoadingSendCode && !isLoadingPasskey,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = if (isLoadingSendCode) stringResource(Res.string.auth_signin_action_sending_code)
                            else stringResource(Res.string.auth_signin_action_send_code)
                        )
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
