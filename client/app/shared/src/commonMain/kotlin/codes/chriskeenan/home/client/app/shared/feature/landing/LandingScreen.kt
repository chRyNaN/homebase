package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import codes.chriskeenan.home.client.app.shared.feature.landing.composable.BrandHeader
import codes.chriskeenan.home.client.app.shared.permission.PermissionRationaleDialog
import codes.chriskeenan.home.client.app.shared.ui.component.GradientButton
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import codes.chriskeenan.home.client.app.shared.theme.ambientBrandBackground
import codes.chriskeenan.home.client.app.shared.theme.isInDarkTheme
import codes.chriskeenan.home.client.app.shared.ui.component.NotificationSnackbar
import codes.chriskeenan.home.client.app.shared.ui.component.showError
import codes.chriskeenan.home.client.app.shared.ui.model.error
import codes.chriskeenan.home.client.app.shared.ui.model.isValid
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.landing_action_login
import home.client.app.shared.generated.resources.landing_header
import home.client.app.shared.generated.resources.landing_host_label
import home.client.app.shared.generated.resources.landing_host_placeholder
import home.client.app.shared.generated.resources.landing_subtitle
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingScreen(
    state: LandingStateModel,
    onHostChange: (host: TextFieldValue) -> Unit,
    onQrCodeScan: () -> Unit,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    Box(
        modifier = modifier.background(MaterialTheme.colorScheme.background)
            .ambientBrandBackground(darkTheme = HomeTheme.preference.isInDarkTheme()),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            BrandHeader(
                modifier = Modifier.fillMaxWidth()
                    .padding(top = 16.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(Res.string.landing_header),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 40.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Text(
                    modifier = Modifier.padding(top = 16.dp),
                    text = stringResource(Res.string.landing_subtitle),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    textAlign = TextAlign.Center,
                )

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = 32.dp),
                    value = state.host.value,
                    onValueChange = onHostChange,
                    singleLine = true,
                    maxLines = 1,
                    enabled = state.host.isEnabled,
                    isError = state.host.isError,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.None,
                        autoCorrectEnabled = false,
                        keyboardType = KeyboardType.Uri,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            onLoginClick()
                        }
                    ),
                    label = {
                        Text(
                            text = stringResource(Res.string.landing_host_label)
                        )
                    },
                    placeholder = {
                        Text(
                            text = stringResource(Res.string.landing_host_placeholder)
                        )
                    },
                    supportingText = state.host.error?.let { error ->
                        @Composable { Text(text = error) }
                    },
                    trailingIcon = {
                        Icon(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .clickable(enabled = state.isQrButtonEnabled) {
                                    onQrCodeScan()
                                }
                                .padding(8.dp),
                            imageVector = Icons.Default.QrCodeScanner,
                            contentDescription = null,
                        )
                    }
                )

                GradientButton(
                    modifier = Modifier.padding(top = 32.dp)
                        .height(52.dp)
                        .widthIn(min = 220.dp)
                        .fillMaxWidth(),
                    enabled = state.isLogInButtonEnabled,
                    onClick = onLoginClick,
                ) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        imageVector = Icons.AutoMirrored.Filled.Login,
                        contentDescription = null
                    )

                    Text(
                        modifier = Modifier.padding(start = 12.dp),
                        text = stringResource(Res.string.landing_action_login),
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = if (state.host.isValid) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .padding(16.dp),
                text = "This is a private system. Unauthorized access is prohibited.",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                textAlign = TextAlign.Center
            )
        }

        if (state.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
            )
        }

        SnackbarHost(
            modifier = Modifier.align(Alignment.BottomCenter)
                .padding(16.dp)
                .windowInsetsPadding(WindowInsets.navigationBars),
            hostState = snackbarHostState,
            snackbar = { data ->
                NotificationSnackbar(data)
            }
        )

        state.errorMessage?.let { errorMessage ->
            LaunchedEffect(errorMessage) {
                snackbarHostState.showError(errorMessage)
            }
        }

        state.cameraPermissionRationaleDialogState?.let { dialogState ->
            val cameraPermissionDialogVisible = remember { mutableStateOf(true) }

            if (cameraPermissionDialogVisible.value) {
                PermissionRationaleDialog(
                    title = dialogState.title,
                    message = dialogState.message,
                    permanentlyDenied = dialogState.permanentlyDeclined,
                    tips = dialogState.tips,
                    onDismiss = {
                        cameraPermissionDialogVisible.value = false
                    },
                    onConfirm = {
                        cameraPermissionDialogVisible.value = false
                    },
                )
            }
        }
    }
}