package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipState
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.composable.GradientButton
import codes.chriskeenan.home.client.core.ui.composable.NotificationSnackbar
import codes.chriskeenan.home.client.core.ui.composable.showError
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import codes.chriskeenan.home.client.core.ui.theme.ambientBrandBackground
import codes.chriskeenan.home.client.core.ui.theme.isInDarkTheme
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.auth_signin_action_send_code
import home.server.frontend.generated.resources.auth_signin_action_sending_code
import home.server.frontend.generated.resources.auth_signin_action_signup
import home.server.frontend.generated.resources.auth_signin_action_use_passkey
import home.server.frontend.generated.resources.auth_signin_action_using_passkey
import home.server.frontend.generated.resources.auth_signin_label_identifier
import home.server.frontend.generated.resources.auth_signin_label_no_account
import home.server.frontend.generated.resources.auth_signin_placeholder_identifier
import home.server.frontend.generated.resources.auth_signin_subtitle
import home.server.frontend.generated.resources.auth_signin_title
import home.server.frontend.generated.resources.auth_signin_toolbar_title
import home.server.frontend.generated.resources.cd_auth_signin_navigate_home
import home.server.frontend.generated.resources.ic_app
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SignInScreen(
    state: SignInStateModel,
    onIdentifierChange: (TextFieldValue) -> Unit,
    onUsePasskey: () -> Unit,
    onSendCode: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier,
    identifierFocusRequester: FocusRequester = remember { FocusRequester() },
) {
    val colorScheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)

    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        identifierFocusRequester.requestFocus()
    }

    Scaffold(
        modifier = modifier.ambientBrandBackground(darkTheme = HomeBaseTheme.isInDarkTheme()),
        containerColor = colorScheme.background,
        contentColor = colorScheme.onBackground,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    TooltipBox(
                        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                        state = remember { TooltipState() },
                        tooltip = {
                            Text(
                                text = stringResource(Res.string.cd_auth_signin_navigate_home),
                            )
                        }
                    ) {
                        Image(
                            modifier = Modifier.padding(horizontal = 16.dp)
                                .sizeIn(maxWidth = 36.dp, maxHeight = 36.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .pointerHoverIcon(PointerIcon.Default)
                                .clickable(enabled = state.isNavigationEnabled) {
                                    onNavigateToHome()
                                }
                                .pointerHoverIcon(PointerIcon.Hand),
                            bitmap = imageResource(Res.drawable.ic_app),
                            contentDescription = stringResource(Res.string.cd_auth_signin_navigate_home),
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(Res.string.auth_signin_toolbar_title)
                    )
                },
                actions = {
                    TextButton(
                        modifier = Modifier.pointerHoverIcon(PointerIcon.Hand),
                        onClick = onNavigateToSignUp,
                        enabled = state.isNavigationEnabled,
                    ) {
                        Text(text = stringResource(Res.string.auth_signin_action_signup))
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { snackbarData ->
                    NotificationSnackbar(
                        snackbarData = snackbarData,
                    )
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = !state.isLoading,
                enter = fadeIn() + slideInVertically(initialOffsetY = { it / 10 }),
                exit = fadeOut()
            ) {
                Card(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 24.dp)
                        .widthIn(max = 560.dp)
                        .clip(shape),
                    colors = CardDefaults.cardColors(
                        containerColor = colorScheme.surface,
                        contentColor = colorScheme.onSurface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    shape = shape,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 22.dp)
                            .verticalScroll(scrollState),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(Res.string.auth_signin_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                        )

                        Text(
                            modifier = Modifier.padding(top = 8.dp),
                            text = stringResource(Res.string.auth_signin_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 32.dp),
                            value = state.identifier.value,
                            onValueChange = onIdentifierChange,
                            leadingIcon = { Icon(Icons.Default.AlternateEmail, contentDescription = null) },
                            label = { Text(stringResource(Res.string.auth_signin_label_identifier)) },
                            placeholder = { Text(stringResource(Res.string.auth_signin_placeholder_identifier)) },
                            supportingText = state.identifier.supporting?.let { supportingText ->
                                @Composable { Text(supportingText) }
                            },
                            isError = state.identifier.isError && state.identifier.isTouched,
                            singleLine = true,
                            enabled = state.isIdentifierEnabled,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    if (state.isIdentifierEnabled) onUsePasskey()
                                }
                            )
                        )

                        GradientButton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 24.dp)
                                .pointerHoverIcon(PointerIcon.Hand),
                            onClick = onUsePasskey,
                            enabled = state.isSubmitEnabled,
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(
                                text = if (state.isSigningIn) {
                                    stringResource(Res.string.auth_signin_action_using_passkey)
                                } else {
                                    stringResource(Res.string.auth_signin_action_use_passkey)
                                }
                            )
                        }

                        OutlinedButton(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 12.dp)
                                .pointerHoverIcon(PointerIcon.Hand),
                            onClick = onSendCode,
                            enabled = state.isSubmitEnabled,
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(
                                text = if (state.isSigningIn) {
                                    stringResource(Res.string.auth_signin_action_sending_code)
                                } else {
                                    stringResource(Res.string.auth_signin_action_send_code)
                                }
                            )
                        }

                        HorizontalDivider(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 32.dp)
                        )

                        Column(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = stringResource(Res.string.auth_signin_label_no_account),
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center
                            )

                            TextButton(
                                modifier = Modifier.padding(top = 8.dp)
                                    .pointerHoverIcon(PointerIcon.Hand),
                                enabled = state.isNavigationEnabled,
                                onClick = onNavigateToSignUp,
                            ) {
                                Text(text = stringResource(Res.string.auth_signin_action_signup))
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = state.isLoading,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                CircularProgressIndicator()
            }

            LaunchedEffect(state.errorMessage) {
                state.errorMessage?.let { error ->
                    snackbarHostState.showError(error)
                }
            }
        }
    }
}