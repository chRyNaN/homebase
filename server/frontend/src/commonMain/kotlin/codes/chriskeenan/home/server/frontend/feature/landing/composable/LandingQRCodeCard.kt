package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
internal fun LandingQRCodeCard(
    painter: Painter,
    onDownloadQr: (() -> Unit)?,
) {
    val colorScheme = MaterialTheme.colorScheme

    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = colorScheme.surfaceVariant,
            contentColor = colorScheme.onSurface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .sizeIn(minWidth = 220.dp, minHeight = 220.dp)
        ) {
            Image(
                painter = painter,
                contentDescription = "Server QR code",
                modifier = Modifier
                    .align(Alignment.Center)
                    .sizeIn(minWidth = 200.dp, minHeight = 200.dp)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
            )

            if (onDownloadQr != null) {
                IconButton(
                    onClick = onDownloadQr,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Download,
                        contentDescription = "Download QR"
                    )
                }
            }
        }
    }
}