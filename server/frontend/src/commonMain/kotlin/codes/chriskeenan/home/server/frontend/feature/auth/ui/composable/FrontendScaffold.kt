package codes.chriskeenan.home.server.frontend.feature.auth.ui.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipState
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.composable.NotificationSnackbar
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme
import codes.chriskeenan.home.client.core.ui.theme.ambientBrandBackground
import codes.chriskeenan.home.client.core.ui.theme.isInDarkTheme
import home.server.frontend.generated.resources.Res
import home.server.frontend.generated.resources.cd_navigate_home
import home.server.frontend.generated.resources.ic_app
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FrontendScaffold(
    title: String? = null,
    homeNavigationVisible: Boolean = true,
    homeNavigationEnabled: Boolean = true,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    scrollState: ScrollState? = rememberScrollState(),
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable BoxScope.() -> Unit
) {
    Scaffold(
        modifier = modifier.ambientBrandBackground(darkTheme = HomeBaseTheme.isInDarkTheme()),
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    if (homeNavigationVisible) {
                        TooltipBox(
                            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                            state = remember { TooltipState() },
                            tooltip = {
                                Text(
                                    text = stringResource(Res.string.cd_navigate_home),
                                )
                            }
                        ) {
                            Image(
                                modifier = Modifier.padding(horizontal = 16.dp)
                                    .sizeIn(maxWidth = 36.dp, maxHeight = 36.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .pointerHoverIcon(PointerIcon.Default)
                                    .clickable(enabled = homeNavigationEnabled) {
                                        onNavigateToHome()
                                    }
                                    .pointerHoverIcon(PointerIcon.Hand),
                                bitmap = imageResource(Res.drawable.ic_app),
                                contentDescription = stringResource(Res.string.cd_navigate_home),
                            )
                        }
                    }
                },
                title = {
                    if (!title.isNullOrBlank()) {
                        Text(
                            text = title
                        )
                    }
                },
                actions = actions,
            )
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { snackbarData ->
                    NotificationSnackbar(
                        snackbarData = snackbarData,
                    )
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
                .then(
                    if (scrollState != null) {
                        Modifier.verticalScroll(scrollState)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            content(this)
        }
    }
}