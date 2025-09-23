package codes.chriskeenan.home.server.backend.feature.home.api.model

import codes.chriskeenan.home.shared.contract.HexColor
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
@Serializable
public data class AppLinkDto public constructor(
    @SerialName(value = "store") public val type: AppLinkTypeDto,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "display_name") public val displayName: String? = null,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "uri") public val uri: String,
    @SerialName(value = "manifest_uri") public val manifestUri: String? = null, // e.g. web app manifest
    @SerialName(value = "package_name") public val packageName: String? = null,
    @SerialName(value = "bundle_id") public val bundleId: String? = null,
    @SerialName(value = "images") public val images: AppLinkImagesDto? = null,
    @SerialName(value = "os") public val os: String? = null, // Optional: windows, macos, linux
    @SerialName(value = "command") public val command: String? = null, // e.g., "brew install homebase"
    @SerialName(value = "instructions") public val instructions: String? = null, // e.g., "Run: brew install homebase"
    @SerialName(value = "theme") public val theme: AppLinkThemeDto? = null,
)

@Serializable
@JvmInline
public value class AppLinkTypeDto public constructor(
    public val value: String
) {

    public companion object Companion {
        public val APP_STORE: AppLinkTypeDto = AppLinkTypeDto("app_store")
        public val GOOGLE_PLAY: AppLinkTypeDto = AppLinkTypeDto("google_play")
        public val SAMSUNG_GALAXY_STORE: AppLinkTypeDto = AppLinkTypeDto("samsung_galaxy_store")
        public val AMAZON_APPSTORE: AppLinkTypeDto = AppLinkTypeDto("amazon")
        public val MICROSOFT_STORE: AppLinkTypeDto = AppLinkTypeDto("microsoft_store")
        public val FDROID: AppLinkTypeDto = AppLinkTypeDto("fdroid")
        public val DIRECT: AppLinkTypeDto = AppLinkTypeDto("direct")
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
@Serializable
public data class AppLinkImagesDto public constructor(
    @SerialName(value = "icon") public val icon: String? = null,
    @SerialName(value = "banner") public val banner: String? = null,
    @SerialName(value = "store_badge") public val storeBadge: String? = null,
    @SerialName(value = "screenshots") public val screenshots: List<String>? = null,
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
@Serializable
public data class AppLinkThemeDto public constructor(
    @SerialName(value = "primary") public val primary: HexColor? = null,
    @SerialName(value = "on_primary") public val onPrimary: HexColor? = null,
    @SerialName(value = "secondary") public val secondary: HexColor? = null,
    @SerialName(value = "on_secondary") public val onSecondary: HexColor? = null,
    @SerialName(value = "tertiary") public val tertiary: HexColor? = null,
    @SerialName(value = "on_tertiary") public val onTertiary: HexColor? = null,
    @SerialName(value = "background") public val background: HexColor? = null,
    @SerialName(value = "on_background") public val onBackground: HexColor? = null,
)

/**
 * Represents a data transfer object (DTO) that provides platform-specific application links
 * related to a home base system. This structure organizes application links into categories
 * such as custom, Android, iOS, web, and desktop platforms.
 *
 * @property custom A list of custom application links, potentially for bespoke or unique configurations.
 * @property android A list of application links specifically for the Android platform.
 * @property ios A list of application links specifically for the iOS platform.
 * @property web A list of application links targeting web-based platforms or environments.
 * @property desktop A list of application links formatted for desktop environments.
 */
@Serializable
public data class HomeBaseInfoAppLinksDto public constructor(
    @SerialName(value = "custom") public val custom: List<AppLinkDto>? = null,
    @SerialName(value = "android") public val android: List<AppLinkDto>? = null,
    @SerialName(value = "ios") public val ios: List<AppLinkDto>? = null,
    @SerialName(value = "web") public val web: List<AppLinkDto>? = null,
    @SerialName(value = "desktop") public val desktop: List<AppLinkDto>? = null,
)