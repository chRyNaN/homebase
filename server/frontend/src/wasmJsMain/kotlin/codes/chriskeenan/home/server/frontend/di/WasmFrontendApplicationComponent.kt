package codes.chriskeenan.home.server.frontend.di

import androidx.compose.ui.platform.UriHandler
import kotlinx.coroutines.CoroutineScope

public actual fun FrontendApplicationComponent.Companion.create(
    uriHandler: UriHandler,
    coroutineScope: CoroutineScope,
): FrontendApplicationComponent = FrontendApplicationComponent::class.create(
    uriHandler = uriHandler,
    coroutineScope = coroutineScope,
)