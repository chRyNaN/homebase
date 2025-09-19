package codes.chriskeenan.home.client.library.media.ui

import android.view.SurfaceView
import android.view.TextureView
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import codes.chriskeenan.home.client.library.media.model.SurfaceType
import codes.chriskeenan.home.client.library.media.player.LocalMediaPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
internal actual fun InternalVideoSurface(
    player: LocalMediaPlayer,
    modifier: Modifier
) {
    VideoSurface(
        player = player,
        modifier = modifier,
        surfaceType = SurfaceType.SurfaceView
    )
}

@Composable
public fun VideoSurface(
    player: LocalMediaPlayer,
    modifier: Modifier,
    surfaceType: SurfaceType,
    coroutineScope: CoroutineScope = rememberCoroutineScope()
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            val layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            when (surfaceType) {
                SurfaceType.SurfaceView -> SurfaceView(context).apply {
                    this.layoutParams = layoutParams
                }

                SurfaceType.TextureView -> TextureView(context).apply {
                    this.layoutParams = layoutParams
                }
            }
        },
        update = { view ->
            coroutineScope.launch {
                when (view) {
                    is SurfaceView -> player.attach(view)
                    is TextureView -> player.attach(view)
                    else -> throw IllegalStateException("Unexpected View type. View MUST be either a 'SurfaceView' or 'TextureView' to attach to 'LocalMediaPlayer'. Instead got '$view'.")
                }
            }
        },
        onReset = {},
        onRelease = { view ->
            player.detach(view)
        })
}

public actual fun isVideoSurfaceOverlaySupported(): Boolean = true