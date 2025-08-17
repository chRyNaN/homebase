package codes.chriskeenan.home.client.app.shared.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler

public actual val InAppPreferredUriHandler: UriHandler
    @Composable
    get() = LocalUriHandler.current