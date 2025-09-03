package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
internal fun LandingLayout(
    domain: String?,
    qrPainter: Painter?,
    onNavigateToSignIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onCopyDomain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 1080.dp)
                .fillMaxWidth()
                .defaultMinSize(minHeight = 250.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface,
                contentColor = colorScheme.onSurface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(24.dp),
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                if (this@BoxWithConstraints.maxWidth > 840.dp) {
                    LandingLargeCardLayout(
                        domain = domain,
                        qrPainter = qrPainter,
                        onCopyDomain = onCopyDomain,
                        onNavigateToSignIn = onNavigateToSignIn,
                        onNavigateToSignUp = onNavigateToSignUp
                    )
                } else {
                    LandingSmallCardLayout(
                        domain = domain,
                        qrPainter = qrPainter,
                        onCopyDomain = onCopyDomain,
                        onNavigateToSignIn = onNavigateToSignIn,
                        onNavigateToSignUp = onNavigateToSignUp
                    )
                }

                LandingFooterNote(
                    modifier = Modifier
                        .padding(top = 24.dp)
                        .align(Alignment.CenterHorizontally),
                )
            }
        }
    }
}