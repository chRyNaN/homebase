package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.landing_qrcode_description
import home.server.frontend.generated.resources.landing_qrcode_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingSmallCardLayout(
    domain: String?,
    qrPainter: Painter?,
    onCopyDomain: () -> Unit,
    onNavigateToSignIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        LandingDetails(
            modifier = Modifier.fillMaxWidth(),
            domain = domain,
            onCopyDomain = onCopyDomain,
            onNavigateToSignIn = onNavigateToSignIn,
            onNavigateToSignUp = onNavigateToSignUp,
        )

        if (qrPainter != null) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                LandingQRCodePanel(
                    modifier = Modifier
                        .padding(top = 28.dp),
                    painter = qrPainter,
                    title = stringResource(Res.string.landing_qrcode_title),
                    description = stringResource(Res.string.landing_qrcode_description),
                )
            }
        }
    }
}