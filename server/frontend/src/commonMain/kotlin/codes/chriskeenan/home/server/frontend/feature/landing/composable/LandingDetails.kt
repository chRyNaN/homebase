package codes.chriskeenan.home.server.frontend.feature.landing.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun LandingDetails(
    domain: String?,
    onCopyDomain: () -> Unit,
    onNavigateToSignIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    modifier: Modifier = Modifier,
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start,
    ) {
        LandingHeader()

        LandingSubtitle(modifier = Modifier.padding(top = 10.dp))

        AnimatedVisibility(
            visible = domain != null,
        ) {
            LandingDomainChip(
                modifier = Modifier.padding(top = 24.dp),
                domain = domain ?: "",
                onClick = onCopyDomain
            )
        }

        LandingActions(
            modifier = Modifier.padding(top = 24.dp),
            onSignIn = onNavigateToSignIn,
            onSignUp = onNavigateToSignUp
        )
    }
}