package codes.chriskeenan.home.client.app.shared.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal actual fun AutoPlayVideo(
    url: String,
    modifier: Modifier,
    poster: (@Composable () -> Unit)?,
) {
    // JVM/Desktop fallback: show poster if provided
    poster?.invoke()
}
