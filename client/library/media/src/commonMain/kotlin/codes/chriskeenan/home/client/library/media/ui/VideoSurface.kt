package codes.chriskeenan.home.client.library.media.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.library.media.player.LocalMediaPlayer

/**
 * A [Composable] component that displays the video content from the provided [LocalMediaPlayer].
 * This function just renders the video content with no controls or extra functionality.
 *
 * ## Example usage
 *
 * ```kotlin
 * VideoSurface(
 *     player = myLocalMediaPlayer,
 *     modifier = Modifier.fillMaxSize()
 * )
 * ```
 */
@Composable
public fun VideoSurface(
    player: LocalMediaPlayer,
    modifier: Modifier = Modifier
) {
    InternalVideoSurface(
        player = player,
        modifier = modifier
    )
}

/**
 * Renders the the video content from the provided [player] to a [Composable]. This is the internal
 * implementation of the [VideoSurface] composable component which delegates to platform specific
 * implementations.
 *
 * **Note:** That the video may not display correctly on the simulator if the audio codec is not
 * available on the platform running the emulator. For instance, this may happen on OSX for FLAC
 * without adding a plugin. Try testing on a physical device is you experience this issue.
 * FIXME: Is there a way around this?
 */
@Composable
internal expect fun InternalVideoSurface(
    player: LocalMediaPlayer,
    modifier: Modifier
)

/**
 * Indicates whether the platform supports overlaying content, on the z-axis, on a [VideoSurface].
 * Not every platform supports [Composable] content put on-top of the [VideoSurface], so for those
 * platforms, content, such as controls, should be placed near the [VideoSurface] instead of
 * overlaid on-top of.
 *
 * For instance, the JVM native surface component for the [VideoSurface] does not currently support
 * [Composable] content on top of it. This is a platform/compose library implementation issue and
 * we have no control over it. So, for the JVM, this function will return `false`, and the video
 * controls and other components should be placed vertically or horizontally next to the
 * [VideoSurface].
 *
 * @return `true` if [Composable] content can overlap, on the z-axis, a [VideoSurface], `false`
 * otherwise.
 */
public expect fun isVideoSurfaceOverlaySupported(): Boolean