package codes.chriskeenan.home.client.app.shared.feature.landing.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.app_name
import home.client.app.shared.generated.resources.ic_app
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun BrandHeader(
    modifier: Modifier = Modifier,
    brandLabel: String = stringResource(Res.string.app_name)
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            modifier = Modifier
                .size(36.dp),
            painter = painterResource(Res.drawable.ic_app),
            contentDescription = null
        )

        Text(
            modifier = Modifier.padding(start = 16.dp),
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        brush = HomeBaseTheme.gradients.secondary,
                        fontWeight = FontWeight.Bold
                    )
                ) { append(brandLabel) }
            },
            style = MaterialTheme.typography.titleMedium.copy(letterSpacing = 0.2.sp)
        )
    }
}