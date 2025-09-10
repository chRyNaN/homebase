package codes.chriskeenan.home.client.app.shared.analytics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.lifecycleScope
import codes.chriskeenan.home.shared.port.telemetry.analytics.ScreenViewAnalyticsEvent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
public fun RecordScreenView(
    name: String,
    coroutineScope: CoroutineScope = LocalLifecycleOwner.current.lifecycleScope
) {
    val analyticsRecorder = rememberAnalyticsRecorder()

    DisposableEffect(Unit) {
        coroutineScope.launch {
            analyticsRecorder.record(
                event = ScreenViewAnalyticsEvent(
                    screenName = name,
                    mode = ScreenViewAnalyticsEvent.Mode.ENTER
                ),
                serializer = ScreenViewAnalyticsEvent.serializer()
            )
        }

        onDispose {
            coroutineScope.launch {
                analyticsRecorder.record(
                    event = ScreenViewAnalyticsEvent(
                        screenName = name,
                        mode = ScreenViewAnalyticsEvent.Mode.EXIT
                    ),
                    serializer = ScreenViewAnalyticsEvent.serializer()
                )
            }
        }
    }
}