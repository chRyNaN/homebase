package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.composable.NotificationSnackbar
import codes.chriskeenan.home.client.core.ui.composable.showSuccess
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import codes.chriskeenan.home.client.core.ui.theme.ambientBrandBackground
import codes.chriskeenan.home.client.core.ui.theme.isInDarkTheme
import codes.chriskeenan.home.server.frontend.feature.landing.composable.LandingLayout
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.app_name
import home.server.frontend.generated.resources.cd_navigate_home
import home.server.frontend.generated.resources.ic_app
import home.server.frontend.generated.resources.landing_notification_copied_to_clipboard
import io.github.alexzhirkevich.qrose.options.QrBrush
import io.github.alexzhirkevich.qrose.options.QrColors
import io.github.alexzhirkevich.qrose.options.solid
import io.github.alexzhirkevich.qrose.rememberQrCodePainter
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingScreen(
    state: LandingStateModel,
    onNavigateToSignIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scrollState = rememberScrollState()
    val clipboard = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .ambientBrandBackground(darkTheme = HomeBaseTheme.isInDarkTheme()),
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 12.dp
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    modifier = Modifier.padding(horizontal = 16.dp)
                        .sizeIn(maxWidth = 36.dp, maxHeight = 36.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    bitmap = imageResource(Res.drawable.ic_app),
                    contentDescription = stringResource(Res.string.cd_navigate_home),
                )

                Text(
                    text = stringResource(Res.string.app_name),
                    style = MaterialTheme.typography.headlineSmall,
                )
            }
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
                .padding(paddingValues)
                .verticalScroll(scrollState),
            contentAlignment = Alignment.Center,
        ) {
            LandingLayout(
                modifier = Modifier.fillMaxSize()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 24.dp
                    ),
                domain = state.domain,
                qrPainter = state.domain?.let { domain ->
                    rememberQrCodePainter(
                        data = domain,
                        colors = QrColors(
                            dark = QrBrush.solid(MaterialTheme.colorScheme.onSurface),
                        )
                    )
                },
                onNavigateToSignIn = onNavigateToSignIn,
                onNavigateToSignUp = onNavigateToSignUp,
                onCopyDomain = {
                    coroutineScope.launch {
                        clipboard.setClipEntry(
                            ClipEntry.withPlainText(state.domain ?: "")
                        )
                        snackbarHostState.showSuccess(getString(Res.string.landing_notification_copied_to_clipboard))
                    }
                },
            )
        }
    }
}