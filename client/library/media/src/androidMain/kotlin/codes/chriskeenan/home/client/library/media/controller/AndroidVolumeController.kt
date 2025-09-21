package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import codes.chriskeenan.home.client.library.media.model.Volume
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

internal class AndroidVolumeController internal constructor(
    private val exoPlayer: ExoPlayer,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : VolumeController,
    Player.Listener {

    override val volume: StateFlow<Volume>
        get() = mutableVolume

    override val deviceVolume: StateFlow<Volume?>
        get() = mutableDeviceVolume

    private val mutableVolume = MutableStateFlow(getVolume())
    private val mutableDeviceVolume = MutableStateFlow<Volume?>(getDeviceVolume())

    @Volatile
    private var lastVolumeValue: Float = exoPlayer.volume

    init {
        exoPlayer.addListener(this)
    }

    override suspend fun volume(value: Float) {
        mutex.withLock {
            val formatted = value.coerceIn(0f, 1f)

            withContext(dispatcher) {
                exoPlayer.volume = formatted
                mutableVolume.value = getVolume(value = formatted)
            }

            if (formatted != 0f) {
                lastVolumeValue = formatted
            }
        }
    }

    override suspend fun mute() {
        volume(value = 0f)
    }

    override suspend fun unmute() {
        volume(value = lastVolumeValue)
    }

    override fun onVolumeChanged(volume: Float) {
        mutableVolume.value = getVolume(value = volume.coerceIn(0f, 1f))
    }

    override fun onDeviceVolumeChanged(volume: Int, muted: Boolean) {
        mutableDeviceVolume.value = getDeviceVolume(
            value = volume.toFloat(),
            isMuted = muted,
        )
    }

    override fun close() {
        exoPlayer.removeListener(this)
    }

    private fun getDeviceVolume(
        value: Float = exoPlayer.deviceVolume.toFloat(),
        isMuted: Boolean = exoPlayer.isDeviceMuted,
    ): Volume = Volume(
        min = 0f,
        max = 1f,
        value = value,
        isMuted = isMuted,
    )

    private fun getVolume(value: Float = exoPlayer.volume): Volume =
        Volume(
            min = 0f,
            max = 1f,
            value = value,
            isMuted = value == 0f,
        )
}