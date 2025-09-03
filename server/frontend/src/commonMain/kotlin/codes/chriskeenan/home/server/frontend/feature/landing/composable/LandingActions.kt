package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.composable.GradientButton
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.landing_action_signin
import home.server.frontend.generated.resources.landing_action_signup
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LandingActions(
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        GradientButton(
            modifier = Modifier.heightIn(min = 48.dp)
                .pointerHoverIcon(PointerIcon.Hand),
            onClick = onSignIn,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Login,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )

            Text(
                modifier = Modifier.padding(start = 10.dp)
                    .pointerHoverIcon(PointerIcon.Hand),
                text = stringResource(Res.string.landing_action_signin),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                )
            )
        }

        TextButton(
            modifier = Modifier.pointerHoverIcon(PointerIcon.Hand),
            onClick = onSignUp
        ) {
            Text(stringResource(Res.string.landing_action_signup))
        }
    }
}