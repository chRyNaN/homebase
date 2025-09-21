package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import codes.chriskeenan.home.client.library.media.model.DeviceVolume
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal class AndroidVolumeController internal constructor(
    private val exoPlayer: ExoPlayer,
) : VolumeController,
    Player.Listener {

    override val volume: StateFlow<Float>
        get() = mutableVolume

    override val deviceVolume: StateFlow<DeviceVolume?>
        get() = mutableDeviceVolume

    private val mutableVolume = MutableStateFlow(exoPlayer.volume)
    private val mutableDeviceVolume = MutableStateFlow<DeviceVolume?>(getDeviceVolume())

    @Volatile
    private var lastVolumeValue: Float = exoPlayer.volume

    private val mutex = Mutex(locked = false)

    init {
        exoPlayer.addListener(this)
    }

    override suspend fun volume(value: Float) {
        mutex.withLock {
            val formatted = value.coerceIn(0f, 1f)

            exoPlayer.volume = formatted
            mutableVolume.value = formatted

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
        mutableVolume.value = volume.coerceIn(0f, 1f)
    }

    override fun onDeviceVolumeChanged(volume: Int, muted: Boolean) {
        mutableDeviceVolume.value = DeviceVolume(
            minVolume = 0,
            maxVolume = 1,
            volume = volume,
            isMuted = muted,
        )
    }

    override fun close() {
        exoPlayer.removeListener(this)
    }

    private fun getDeviceVolume(): DeviceVolume =
        DeviceVolume(
            minVolume = 0,
            maxVolume = 1,
            volume = exoPlayer.deviceVolume,
            isMuted = exoPlayer.isDeviceMuted,
        )
}