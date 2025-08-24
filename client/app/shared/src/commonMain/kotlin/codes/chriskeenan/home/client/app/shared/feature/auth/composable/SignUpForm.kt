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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import home.client.app.shared.generated.resources.auth_signup_action_sign_up
import home.client.app.shared.generated.resources.auth_signup_action_signing_up
import home.client.app.shared.generated.resources.auth_signup_label_display_name_optional
import home.client.app.shared.generated.resources.auth_signup_label_email
import home.client.app.shared.generated.resources.auth_signup_label_username
import org.jetbrains.compose.resources.stringResource

/**
 * A self-contained Sign-Up form composable.
 *
 * Stateless regarding the actual field values; caller owns state and validation.
 * No automatic defaulting is performed; username suggestions or defaults should be
 * handled by the caller (e.g., ViewModel) if desired.
 */
@Composable
public fun SignUpForm(
    email: TextFieldStateModel,
    username: TextFieldStateModel,
    displayName: TextFieldStateModel,
    onEmailChange: (TextFieldValue) -> Unit,
    onUsernameChange: (TextFieldValue) -> Unit,
    onDisplayNameChange: (TextFieldValue) -> Unit,
    onSignUp: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    isSignUpEnabled: Boolean = true,
    title: String = "Create your account",
    subtitle: String? = null,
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
        // Optional toggle action (e.g., switch to Sign In)
        if (!toggleLinkLabel.isNullOrBlank() && onToggleClick != null) {
            androidx.compose.material3.TextButton(
                onClick = onToggleClick,
                enabled = !isLoading,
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

                    // Email
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = email.value,
                        onValueChange = onEmailChange,
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                        label = { Text(stringResource(Res.string.auth_signup_label_email)) },
                        supportingText = email.supporting?.let { supportingText ->
                            @Composable { Text(supportingText) }
                        },
                        isError = email.isError,
                        singleLine = true,
                        enabled = !isLoading,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { /* move focus via default */ })
                    )

                    Spacer(Modifier.height(12.dp))

                    // Username
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = username.value,
                        onValueChange = onUsernameChange,
                        leadingIcon = { Icon(Icons.Default.AlternateEmail, contentDescription = null) },
                        label = { Text(stringResource(Res.string.auth_signup_label_username)) },
                        supportingText = username.supporting?.let { supportingText ->
                            @Composable { Text(supportingText) }
                        },
                        isError = username.isError,
                        singleLine = true,
                        enabled = !isLoading,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Ascii,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { /* move focus via default */ })
                    )

                    Spacer(Modifier.height(12.dp))

                    // Display name (optional)
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = displayName.value,
                        onValueChange = onDisplayNameChange,
                        leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null) },
                        label = { Text(stringResource(Res.string.auth_signup_label_display_name_optional)) },
                        supportingText = displayName.supporting?.let { supportingText ->
                            @Composable { Text(supportingText) }
                        },
                        isError = displayName.isError,
                        singleLine = true,
                        enabled = !isLoading,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = { if (isSignUpEnabled && !isLoading) onSignUp() })
                    )

                    Spacer(Modifier.height(20.dp))

                    GradientButton(
                        onClick = onSignUp,
                        enabled = isSignUpEnabled && !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    ) {
                        Text(
                            text = if (isLoading) stringResource(Res.string.auth_signup_action_signing_up)
                            else stringResource(Res.string.auth_signup_action_sign_up)
                        )
                    }

                    Spacer(Modifier.height(4.dp))

                    // TODO:
                    // Subtle helper text area (left to caller for validation messaging)
                    // This space keeps layout stable across platforms.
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
