package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.landing_subtitle
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingSubtitle(
    text: String = stringResource(Res.string.landing_subtitle),
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.bodyLarge.copy(
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 22.sp
        ),
        textAlign = TextAlign.Start,
    )
}