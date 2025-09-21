package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.PictureInPictureModeStateModel
import kotlinx.coroutines.flow.StateFlow

/**
 * A component that handles toggling between Picture-in-Picture (PIP) Mode for the platform.
 *
 * > [!Note]
 * > Not all platforms support all functionality; In the case that a platform does not support a
 * > function call, that function will be a no operation. For instance, Android does not support
 * > programmatic exiting of PIP Mode, so on Android, the [exitPictureInPictureMode] function will
 * > be a no-op and will always return `false`.
 *
 * > [!Note]
 * > This component is not designed to be used independently. It is designed to be used in
 * > coordination with a media player component as it needs to obtain the relevant information
 * > about the currently playing content. Therefore, the [LocalMediaPlayer] implements this
 * > [PictureInPictureModeController] component.
 *
 * > [!Note]
 * > Android will require adding the following to the Activity tag (for the Activity that is
 * > associated with the [LocalMediaPlayer] instance) in the Android Manifest file:
 * > ```
 * > android:supportsPictureInPicture="true"
 * > android:configChanges="orientation|screenLayout|screenSize|smallestScreenSize"
 * > ```
 * > For more information, see the Android Documentation:
 * > https://developer.android.com/develop/ui/compose/system/picture-in-picture
 */
public interface PictureInPictureModeController : Controller {

    /**
     * The current [PictureInPictureModeStateModel] [State].
     */
    public val pictureInPicture: StateFlow<PictureInPictureModeStateModel>

    /**
     * Updates the current values to be used in PIP Mode.
     *
     * @param [isEnabled] Whether PIP Mode is enabled. If this is `false`, then invoking the
     * [PictureInPictureModeController.enterPictureInPictureMode] function will do nothing. Note
     * that changing this value while in PIP Mode will not exit PIP Mode. Instead, it will only
     * take effect the next time attempting to enter PIP Mode. This corresponds to the
     * [PictureInPictureModeStateModel.isEnabled] property.
     *
     * @param [isAutoEnterEnabled] Whether the platform can automatically enter PIP Mode on certain
     * conditions, such as the User selecting the 'Home' button on the device. This corresponds to
     * the [PictureInPictureModeStateModel.isAutoEnterEnabled] property.
     *
     * @see [PictureInPictureModeStateModel.isEnabled]
     * @see [PictureInPictureModeStateModel.isAutoEnterEnabled]
     * @see [PictureInPictureModeController.enterPictureInPictureMode]
     */
    public suspend fun pictureInPicture(
        isEnabled: Boolean,
        isAutoEnterEnabled: Boolean
    )

    /**
     * Attempts to enter PIP Mode. This determines whether PIP Mode should be entered, using the
     * [PictureInPictureModeStateModel.isSupported], [PictureInPictureModeStateModel.isEnabled],
     * and [PictureInPictureModeContent.isInPlayState] properties. If it is determined that PIP
     * Mode should be entered, it will attempt to invoke the platform specific function to do so,
     * and return a value of `true`. Otherwise, a value of `false` will be returned.
     *
     * @return `true` if the platform specific function was invoked to enter PIP Mode, otherwise,
     * `false`, meaning PIP Mode could not be entered.
     *
     * @see [PictureInPictureModeStateModel.shouldEnterPictureInPictureMode]
     */
    public suspend fun enterPictureInPictureMode(): Boolean

    /**
     * Attempts to exit PIP Mode. Note that not all platforms support programmatically exiting PIP
     * Mode and instead rely on the User to choose when to close the PIP Mode window. For the
     * platforms that don't support this functionality, this function is a no operation.
     *
     * @return `true` if the platform specific function was invoked to exit PIP Mode, otherwise,
     * `false`, meaning PIP Mode could not be exited or we are not currently in PIP Mode.
     */
    public suspend fun exitPictureInPictureMode(): Boolean

    public companion object
}