package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.app_name
import home.server.frontend.generated.resources.landing_header
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingHeader(
    modifier: Modifier = Modifier,
    brush: Brush = HomeBaseTheme.gradients.primary,
    title: AnnotatedString = buildAnnotatedString {
        append(stringResource(Res.string.landing_header))
        withStyle(SpanStyle(brush = brush)) {
            append(stringResource(Res.string.app_name))
        }
    },
) {
    Text(
        modifier = modifier,
        text = title,
        style = MaterialTheme.typography.headlineLarge.copy(
            fontWeight = FontWeight.SemiBold,
            lineHeight = 40.sp
        ),
        textAlign = TextAlign.Start
    )
}