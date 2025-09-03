package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.sizeIn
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
internal fun LandingLargeCardLayout(
    domain: String?,
    qrPainter: Painter?,
    onCopyDomain: () -> Unit,
    onNavigateToSignIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        LandingDetails(
            modifier = Modifier
                .weight(1f),
            domain = domain,
            onCopyDomain = onCopyDomain,
            onNavigateToSignIn = onNavigateToSignIn,
            onNavigateToSignUp = onNavigateToSignUp,
        )

        if (qrPainter != null) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.End,
            ) {
                LandingQRCodePanel(
                    modifier = Modifier
                        .sizeIn(maxWidth = 350.dp),
                    painter = qrPainter,
                    title = stringResource(Res.string.landing_qrcode_title),
                    description = stringResource(Res.string.landing_qrcode_description),
                )
            }
        }
    }
}