package codes.chriskeenan.home.client.library.media.model

import codes.chriskeenan.home.client.library.media.controller.PictureInPictureModeController

/**
 * Represents the current state associated with a [PictureInPictureModeController] for the use of
 * the system's Picture-in-Picture (PIP) Mode.
 *
 * > [!Note]
 * > Not all platforms support all properties; In the case a platform does not support a property,
 * > that value will be ignored.
 *
 * @property [isSupported] Whether the current platform supports PIP Mode. This is derived from the
 * platform and cannot be manually changed.
 *
 * @property [isEnabled] Whether PIP Mode is currently enabled. If this is `false`, then calls to
 * [PictureInPictureModeController.enterPictureInPictureMode] will fail. This value is toggled via
 * the [PictureInPictureModeController.pictureInPicture] function. Defaults to `true`.
 *
 * @property [isActive] Whether PIP Mode is currently active. This is derived from the current
 * PIP Mode state via the [PictureInPictureModeController.enterPictureInPictureMode] and
 * [PictureInPictureModeController.pictureInPicture] functions.
 *
 * @property [isAutoEnterEnabled] Whether the platform can automatically enter PIP Mode on certain
 * conditions, such as the User selecting the 'Home' button on the device. This value is toggled
 * via the [PictureInPictureModeController.pictureInPicture] function. Defaults to `true`.
 *
 * @property [isExitSupported] Whether the platform supports explicitly exiting from PIP Mode from
 * code. Not all platforms support this and rely on the User to exit PIP Mode. If this is `false`,
 * then calls to [PictureInPictureModeController.exitPictureInPictureMode] will fail. This is
 * derived from the platform and cannot be manually changed.
 *
 * @property [content] The [PictureInPictureModeContent] that is currently being displayed, or
 * about to be displayed, in PIP Mode. This contains useful information about content for the
 * system to help with changing between the PIP Mode state. This value is updated via the
 * [PictureInPictureModeController.pictureInPicture] function.
 */
public data class PictureInPictureModeStateModel public constructor(
    public val isSupported: Boolean = false,
    public val isEnabled: Boolean = true,
    public val isActive: Boolean = false,
    public val isAutoEnterEnabled: Boolean = true,
    public val isExitSupported: Boolean = false,
    public val content: PictureInPictureModeContent? = null
)

/**
 * Determines whether a call to [PictureInPictureModeController.enterPictureInPictureMode] will
 * actually attempt to enter the platform's PIP Mode based off of this current
 * [PictureInPictureModeStateModel]. This is used internally from the
 * [PictureInPictureModeController.enterPictureInPictureMode] function to determine whether PIP
 * Mode should be entered.
 *
 * @see [PictureInPictureModeController.enterPictureInPictureMode]
 */
public val PictureInPictureModeStateModel.shouldEnterPictureInPictureMode: Boolean
    get() = !isActive && isSupported && isEnabled && content?.isInPlayState == true