package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.DeviceVolume
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

/**
 * Represents a component that can control audio volume for a device.
 */
public interface VolumeController : Controller {

    /**
     * Represents the current volume for this [VolumeController]. This should be a value between
     * `0.0f` and `1.0f` inclusive, where a value of `0.0f` means that there is no audio (silence),
     * and a value of `1.0f` means it is at the loudest volume setting (unity gain, signal
     * unchanged).
     *
     * @see [VolumeController.volume] function for setting the volume value.
     */
    public val volume: StateFlow<Float>

    /**
     * Represents the current [DeviceVolume], or `null` if that information is not available.
     */
    public val deviceVolume: StateFlow<DeviceVolume?>

    /**
     * Changes the current linear output volume of all audio channels. This should be a value
     * between `0.0f` and `1.0f` inclusive, where a value of `0.0f` means that there is no audio
     * (silence), and a value of `1.0f` means it is at the loudest volume setting (unity gain,
     * signal unchanged).
     *
     * @see [VolumeController.volume] property for accessing the current volume value.
     */
    public suspend fun volume(value: Float)

    /**
     * Mutes the current [VolumeController.volume] by setting it to `0f`.
     *
     * @see [VolumeController.volume] property for the current value.
     * @see [VolumeController.volume] function for setting the value.
     */
    public suspend fun mute()

    /**
     * Un-mutes the current [VolumeController.volume] value by setting it to the last non-zero
     * value. If the volume is currently not muted, then this function does nothing.
     *
     * @see [VolumeController.volume] property for the current value.
     * @see [VolumeController.volume] function for setting the value.
     */
    public suspend fun unmute()

    public companion object
}

/**
 * Determines if the [VolumeController.volume] is currently muted, meaning it has a value of
 * `0.0f`.
 *
 * This is a convenience property for the following condition:
 * ```kotlin
 * this.volume.value == 0f
 * ```
 *
 * @see [VolumeController.volume] property for the current value.
 * @see [VolumeController.volume] function for setting the value.
 */
public val VolumeController.isMuted: Flow<Boolean>
    inline get() = this.volume.map { volume.value == 0f }