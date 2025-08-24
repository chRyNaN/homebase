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
import androidx.compose.material.icons.filled.Lock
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
import home.client.app.shared.generated.resources.auth_otp_action_verify
import home.client.app.shared.generated.resources.auth_otp_action_verifying
import home.client.app.shared.generated.resources.auth_otp_hint_code_digits
import home.client.app.shared.generated.resources.auth_otp_label_code
import org.jetbrains.compose.resources.stringResource

/**
 * A self-contained OTP code verification form.
 *
 * Stateless regarding field values; the caller owns state and validation.
 */
@Composable
public fun OtpCodeForm(
    code: TextFieldStateModel,
    onCodeChange: (TextFieldValue) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    isSubmitEnabled: Boolean = true,
    title: String = "Verify your email",
    maxCount: Int = 6,
    subtitle: String? = null,
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)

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

                    // OTP Code
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = code.value,
                        onValueChange = { newValue ->
                            // Allow only digits, up to a sensible max (e.g., 6)
                            val filtered = newValue.text.filter { it.isDigit() }.take(maxCount)
                            val adjusted = if (filtered == newValue.text) newValue else newValue.copy(text = filtered)
                            onCodeChange(adjusted)
                        },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                        label = { Text(stringResource(Res.string.auth_otp_label_code)) },
                        placeholder = { Text(stringResource(Res.string.auth_otp_hint_code_digits)) },
                        supportingText = code.supporting?.let { supportingText ->
                            @Composable { Text(supportingText) }
                        },
                        isError = code.isError,
                        singleLine = true,
                        enabled = !isLoading,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.NumberPassword,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = { if (isSubmitEnabled && !isLoading) onSubmit() })
                    )

                    Spacer(Modifier.height(20.dp))

                    GradientButton(
                        onClick = onSubmit,
                        enabled = isSubmitEnabled && !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    ) {
                        Text(
                            text = if (isLoading) stringResource(Res.string.auth_otp_action_verifying)
                            else stringResource(Res.string.auth_otp_action_verify)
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
