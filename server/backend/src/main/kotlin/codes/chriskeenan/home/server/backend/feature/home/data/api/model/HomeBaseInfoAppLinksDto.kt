package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public class HomeBaseInfoAppLinksDto public constructor(
    @SerialName(value = "custom") public val custom: String? = null,
    @SerialName(value = "android") public val android: HomeBaseInfoAndroidAppLinksDto? = null,
    @SerialName(value = "ios") public val ios: HomeBaseInfoIosAppLinksDto? = null,
    @SerialName(value = "web") public val web: HomeBaseInfoWebLinksDto? = null,
    @SerialName(value = "desktop") public val desktop: HomeBaseInfoDesktopAppLinksDto? = null,
)

@Serializable
public data class HomeBaseInfoAndroidAppLinksDto public constructor(
    @SerialName(value = "google_play") public val googlePlay: String? = null,
    @SerialName(value = "amazon") public val amazonAppstore: String? = null,
    @SerialName(value = "galaxy") public val samsungGalaxyStore: String? = null,
    @SerialName(value = "microsoft") public val microsoftStore: String? = null,
    @SerialName(value = "fdroid") public val fdroid: String? = null,
    @SerialName(value = "direct") public val direct: String? = null,
)

@Serializable
public data class HomeBaseInfoIosAppLinksDto public constructor(
    @SerialName(value = "app_store") public val appStore: String? = null,
)

@Serializable
public data class HomeBaseInfoWebLinksDto public constructor(
    @SerialName(value = "direct") public val direct: String? = null,
)

@Serializable
public data class HomeBaseInfoDesktopAppLinksDto public constructor(
    @SerialName(value = "direct") public val direct: String? = null,
)