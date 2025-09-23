package codes.chriskeenan.home.server.backend.feature.home.domain.model

import codes.chriskeenan.home.shared.contract.HexColor

/**
 * Represents a data transfer object for application links, providing essential metadata and optional
 * additional properties to describe, categorize, and interact with application links across various
 * platforms, operating systems, and contexts.
 *
 * @property type The type or store category of the link (e.g., app store, marketplace, etc.).
 * @property name The unique identifier or name for the app link.
 * @property displayName An optional human-readable name for the app link.
 * @property description An optional text field describing the app link or its purpose.
 * @property uri The URI or primary link associated with the app.
 * @property manifestUri An optional URI pointing to the web app's manifest file.
 * @property packageName An optional package name used for Android app identification.
 * @property bundleId An optional bundle identifier used for iOS app identification.
 * @property images An optional structured set of images associated with the app link.
 * @property os An optional field specifying the operating system supported by the app (e.g., windows, macos, linux).
 * @property command An optional command string used for executing application installations or actions.
 * @property instructions An optional string providing installation or usage instructions for the app.
 * @property theme An optional theming configuration to customize the visual presentation of the app link.
 */
public data class AppLink public constructor(
    public val type: AppLinkType,
    public val name: String,
    public val displayName: String? = null,
    public val description: String? = null,
    public val uri: String,
    public val manifestUri: String? = null, // e.g. web app manifest
    public val packageName: String? = null,
    public val bundleId: String? = null,
    public val images: AppLinkImages? = null,
    public val os: String? = null, // Optional: windows, macos, linux
    public val command: String? = null, // e.g., "brew install homebase"
    public val instructions: String? = null, // e.g., "Run: brew install homebase"
    public val theme: AppLinkTheme? = null,
)

@JvmInline
public value class AppLinkType public constructor(
    public val value: String
) {

    public companion object Companion {
        public val APP_STORE: AppLinkType = AppLinkType("app_store")
        public val GOOGLE_PLAY: AppLinkType = AppLinkType("google_play")
        public val SAMSUNG_GALAXY_STORE: AppLinkType = AppLinkType("samsung_galaxy_store")
        public val AMAZON_APPSTORE: AppLinkType = AppLinkType("amazon")
        public val MICROSOFT_STORE: AppLinkType = AppLinkType("microsoft_store")
        public val FDROID: AppLinkType = AppLinkType("fdroid")
        public val DIRECT: AppLinkType = AppLinkType("direct")
    }
}

/**
 * Represents image resources associated with app links, including icons, banners, store badges,
 * and application screenshots. This data class is primarily utilized to provide visual elements
 * within different app link contexts.
 *
 * @property icon The URL of the primary icon image for the app link (optional).
 * @property banner The URL of the banner image associated with the app link (optional).
 * @property storeBadge The URL of the store badge image, typically used to represent application
 *     availability in a specific app store (optional).
 * @property screenshots A list of URLs representing screenshots of the application. These images
 *     can be used for previewing the app experience (optional).
 */
public data class AppLinkImages public constructor(
    public val icon: String? = null,
    public val banner: String? = null,
    public val storeBadge: String? = null,
    public val screenshots: List<String>? = null,
)

/**
 * Represents a theming configuration for application links, specifying color values for different
 * UI elements associated with an application link. Each color is defined as an optional [HexColor],
 * allowing for theming to be either partially or fully customized based on the context.
 *
 * @property primary The primary color used in theming.
 * @property onPrimary The color used for content displayed on the primary backdrop.
 * @property secondary The secondary color used in theming.
 * @property onSecondary The color used for content displayed on the secondary backdrop.
 * @property tertiary The tertiary color used in theming.
 * @property onTertiary The color used for content displayed on the tertiary backdrop.
 * @property background The background color used in theming.
 * @property onBackground The color used for content displayed on the background.
 */
public data class AppLinkTheme public constructor(
    public val primary: HexColor? = null,
    public val onPrimary: HexColor? = null,
    public val secondary: HexColor? = null,
    public val onSecondary: HexColor? = null,
    public val tertiary: HexColor? = null,
    public val onTertiary: HexColor? = null,
    public val background: HexColor? = null,
    public val onBackground: HexColor? = null,
)

/**
 * Represents a structured collection of application link groups categorized by platform type.
 * This class is designed to contain dynamic and platform-specific links, enabling users to seamlessly
 * navigate between application instances on various supported platforms.
 *
 * Each property holds a specific list of AppLinkDto objects applicable to a particular platform
 * or context. The links provide relevant metadata and details needed to interact with or access
 * applications for that platform.
 *
 * @property custom A list of custom or non-standard application links that do not fit into predefined platform categories.
 * @property android A list of application links that are specific to the Android platform.
 * @property ios A list of application links that are specific to the iOS platform.
 * @property web A list of application links that are accessed via a web browser or intended for web contexts.
 * @property desktop A list of application links that are specific to desktop environments or platforms.
 */
public data class HomeBaseInfoAppLinks public constructor(
    public val custom: List<AppLink>? = null,
    public val android: List<AppLink>? = null,
    public val ios: List<AppLink>? = null,
    public val web: List<AppLink>? = null,
    public val desktop: List<AppLink>? = null,
)