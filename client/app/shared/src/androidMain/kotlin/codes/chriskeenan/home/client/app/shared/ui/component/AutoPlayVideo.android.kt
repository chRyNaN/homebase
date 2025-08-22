package codes.chriskeenan.home.client.app.shared.ui.component

import android.net.Uri
import android.widget.VideoView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
internal actual fun AutoPlayVideo(
    url: String,
    modifier: Modifier,
    poster: (@Composable () -> Unit)?,
) {
    // Simple VideoView-based autoplay (muted, looping)
    AndroidView(
        modifier = modifier,
        factory = { context ->
            VideoView(context).apply {
                setVideoURI(Uri.parse(url))
                setOnPreparedListener { mp ->
                    try {
                        mp.isLooping = true
                        mp.setVolume(0f, 0f)
                        start()
                    } catch (_: Throwable) {
                        // ignore
                    }
                }
            }
        },
        update = { view ->
            try {
                if (!view.isPlaying) view.start()
            } catch (_: Throwable) {
                // ignore
            }
        }
    )
}
