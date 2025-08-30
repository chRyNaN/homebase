package codes.chriskeenan.home.server.frontend

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.window.ComposeViewport
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.di.create

@OptIn(ExperimentalComposeUiApi::class)
public fun main() {
    ComposeViewport(
        viewportContainerId = "root"
    ) {
        val uriHandler = LocalUriHandler.current
        val coroutineScope = rememberCoroutineScope()
        val applicationComponent = FrontendApplicationComponent.create(
            uriHandler = uriHandler,
            coroutineScope = coroutineScope,
        )

        FrontendApp(
            modifier = Modifier.fillMaxSize(),
            applicationComponent = applicationComponent,
        )
    }
}