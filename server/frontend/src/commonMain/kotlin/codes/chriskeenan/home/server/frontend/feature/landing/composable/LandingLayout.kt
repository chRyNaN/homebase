package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import codes.chriskeenan.home.client.core.ui.theme.ambientBrandBackground
import codes.chriskeenan.home.client.core.ui.theme.isInDarkTheme
import kotlinx.coroutines.launch

@Composable
internal fun LandingLayout(
    domain: String,
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    modifier: Modifier = Modifier,
    qrPainter: Painter? = null, // Provide a generated QR Painter (optional)
    onDownloadQr: (() -> Unit)? = null,
) {
    val colorScheme = MaterialTheme.colorScheme
    val clipboard = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .ambientBrandBackground(darkTheme = HomeBaseTheme.isInDarkTheme()),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 1080.dp)
                .fillMaxWidth()
                .defaultMinSize(minHeight = 300.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface,
                contentColor = colorScheme.onSurface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(24.dp),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                FlowRow {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.Start,
                    ) {
                        LandingHeader()

                        LandingSubtitle(modifier = Modifier.padding(top = 10.dp))

                        LandingDomainChip(
                            modifier = Modifier.padding(top = 24.dp),
                            domain = domain,
                            onClick = {
                                coroutineScope.launch {
                                    clipboard.setClipEntry(
                                        ClipEntry.withPlainText(domain)
                                    )
                                }
                            }
                        )

                        LandingActions(
                            modifier = Modifier.padding(top = 24.dp),
                            onSignIn = onSignIn,
                            onSignUp = onSignUp
                        )
                    }

                    AnimatedVisibility(visible = qrPainter != null, enter = fadeIn(), exit = fadeOut()) {
                        LandingQRCodePanel(
                            painter = qrPainter!!,
                            title = "Connect from the mobile app",
                            description = "Scan this code with the mobile app to automatically use this server.",
                            onDownloadQr = onDownloadQr
                        )
                    }
                }

                LandingFooterNote(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 16.dp)
                )
            }
        }
    }
}