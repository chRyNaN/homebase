package codes.chriskeenan.home.client.library.media.controller

import android.app.PictureInPictureParams
import android.os.Build
import android.util.Rational
import androidx.activity.ComponentActivity
import androidx.compose.ui.unit.IntSize
import androidx.core.app.PictureInPictureModeChangedInfo
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import codes.chriskeenan.home.client.library.media.model.PictureInPictureModeContent
import codes.chriskeenan.home.client.library.media.model.PictureInPictureModeStateModel
import codes.chriskeenan.home.client.library.media.model.shouldEnterPictureInPictureMode
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

internal class AndroidPictureInPictureModeController internal constructor(
    private val activity: ComponentActivity?,
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
    private val enterOnUserLeave: Boolean = false,
) : PictureInPictureModeController,
    Player.Listener {

    override val pictureInPicture: StateFlow<PictureInPictureModeStateModel>
        get() = mutablePictureInPicture

    private val mutablePictureInPicture = MutableStateFlow(
        PictureInPictureModeStateModel(
            isSupported = activity != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.N
        )
    )

    private val pictureInPictureModeChangedListener: (PictureInPictureModeChangedInfo) -> Unit =
        { info ->
            mutablePictureInPicture.value = pictureInPicture.value.copy(
                isActive = info.isInPictureInPictureMode
            )
        }

    private val userLeaveHintListener: () -> Unit = {
        if (enterOnUserLeave) {
            performEnterPictureInPictureMode()
        }
    }

    init {
        player.addListener(this)

        activity?.addOnPictureInPictureModeChangedListener(pictureInPictureModeChangedListener)

        // FIXME: activity?.addOnUserLeaveHintListener(userLeaveHintListener)
    }

    override suspend fun pictureInPicture(isEnabled: Boolean, isAutoEnterEnabled: Boolean) {
        mutex.withLock {
            withContext(dispatcher) {
                mutablePictureInPicture.value = pictureInPicture.value.copy(
                    isEnabled = isEnabled,
                    isAutoEnterEnabled = isAutoEnterEnabled
                )
            }
        }
    }

    @Suppress("DEPRECATION")
    override suspend fun enterPictureInPictureMode(): Boolean =
        mutex.withLock {
            withContext(dispatcher) {
                performEnterPictureInPictureMode()
            }
        }

    // Android does not support programmatic exiting of PIP Mode.
    override suspend fun exitPictureInPictureMode(): Boolean = false

    override fun onIsPlayingChanged(isPlaying: Boolean) {
        super.onIsPlayingChanged(isPlaying)

        mutablePictureInPicture.value = getCurrentState()
    }

    override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
        super.onMediaItemTransition(mediaItem, reason)

        mutablePictureInPicture.value = getCurrentState()
    }

    override fun onVideoSizeChanged(videoSize: VideoSize) {
        super.onVideoSizeChanged(videoSize)

        mutablePictureInPicture.value = getCurrentState()
    }

    override fun close() {
        player.removeListener(this)

        activity?.removeOnPictureInPictureModeChangedListener(pictureInPictureModeChangedListener)

        // FIXME: activity?.removeOnUserLeaveHintListener(userLeaveHintListener)
    }

    private fun performEnterPictureInPictureMode(): Boolean {
        // FIXME: val activity = this@AndroidLocalPictureInPictureModeController.activity

        if (
            activity == null ||
            !pictureInPicture.value.shouldEnterPictureInPictureMode ||
            Build.VERSION.SDK_INT < Build.VERSION_CODES.N
        ) {
            mutablePictureInPicture.value = pictureInPicture.value.copy(isActive = false)

            return false
        }

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val params = pictureInPicture.value.toParams()

                if (params != null) {
                    activity.enterPictureInPictureMode(params)
                } else {
                    activity.enterPictureInPictureMode()
                }
            } else {
                activity.enterPictureInPictureMode()
            }
        } catch (_: Exception) {
            // Android will throw an exception if the Activity is not setup in the AndroidManifest
            // file correctly to support picture-in-picture mode.
            // https://developer.android.com/develop/ui/compose/system/picture-in-picture#set-app
            mutablePictureInPicture.value = pictureInPicture.value.copy(isActive = false)

            return false
        }

        mutablePictureInPicture.value = pictureInPicture.value.copy(isActive = true)

        return true
    }

    private fun getCurrentState(): PictureInPictureModeStateModel =
        pictureInPicture.value.copy(
            content = PictureInPictureModeContent(
                isInPlayState = player.isPlaying || player.isPlayingAd,
                size = player.videoSize.let { size ->
                    IntSize(
                        width = size.width,
                        height = size.height
                    )
                },
                expandedSize = null,
                title = player.currentMediaItem?.mediaMetadata?.title?.toString(),
                subtitle = player.currentMediaItem?.mediaMetadata?.subtitle?.toString()
            )
        )

    /**
     * Converts this [PictureInPictureModeStateModel] instance into [PictureInPictureParams] for
     * use with the Android platform.
     */
    private fun PictureInPictureModeStateModel.toParams(): PictureInPictureParams? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return null

        val builder = PictureInPictureParams.Builder()

        this.content?.size?.let { size ->
            builder.setAspectRatio(size.toAspectRatio())
        }

        this.content?.sourceRectHint?.let { sourceRectHint ->
            val rect = android.graphics.Rect(
                sourceRectHint.left,
                sourceRectHint.top,
                sourceRectHint.right,
                sourceRectHint.bottom
            )

            builder.setSourceRectHint(rect)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            builder.setAutoEnterEnabled(this.isAutoEnterEnabled)

            builder.setSeamlessResizeEnabled(this.content?.isSeamlessResizeEnabled ?: true)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            builder.setTitle(this.content?.title)
            builder.setSubtitle(this.content?.title)

            this.content?.expandedSize?.let { expandedSize ->
                builder.setExpandedAspectRatio(expandedSize.toAspectRatio())
            }
        }

        // TODO: Source Rect:
        //  https://developer.android.com/develop/ui/compose/system/picture-in-picture#use_setsourcerecthint_to_implement_a_smooth_animation

        return builder.build()
    }

    /**
     * Converts this [IntSize] to a [Rational] representing an aspect ratio of [IntSize.width] /
     * [IntSize.height].
     */
    private fun IntSize.toAspectRatio(): Rational {
        // According to Android's PictureInPictureParams docs: the aspect ratio is defined as the
        // desired width / height, and does not change upon device rotation.
        var width = this.width
        var height = this.height
        val gcd = gcd(width, height)

        // If the GCD was greater than 1, divide both the width and height to reduce their values
        // proportionately.
        if (gcd > 1) {
            width /= gcd
            height /= gcd
        }

        // This value must be between 2.39:1 and 1:2.39 (inclusive).
        return when {
            width / height.toFloat() > 2.39f -> Rational((2.39f * height).toInt(), height)
            width / height.toFloat() < (1 / 2.39f) -> Rational(width, (2.39f * width).toInt())
            else -> Rational(width, height)
        }
    }

    /**
     * Finds the Greatest Common Denominator (GCD) between two numbers using Euclid's algorithm. It doesn't matter
     * which order the numbers are provided in to the function. Note that this implementation uses recursion.
     */
    private fun gcd(a: Int, b: Int): Int {
        val min = minOf(a, b)
        val max = maxOf(a, b)

        if (min == 0) {
            return max
        }

        return gcd(a = min, b = max % min)
    }
}