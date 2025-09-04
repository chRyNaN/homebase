package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.landing_footer
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingFooterNote(
    text: String = stringResource(Res.string.landing_footer),
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 900.dp)
            .padding(horizontal = 16.dp),
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 16.sp
        ),
        textAlign = TextAlign.Center
    )
}