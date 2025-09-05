package codes.chriskeenan.home.server.backend.feature.home.data.model

public class HomeBaseInfoAppLinks public constructor(
    public val custom: String? = null,
    public val android: HomeBaseInfoAndroidAppLinks? = null,
    public val ios: HomeBaseInfoIosAppLinks? = null,
    public val web: HomeBaseInfoWebLinks? = null,
    public val desktop: HomeBaseInfoDesktopAppLinks? = null,
)

public data class HomeBaseInfoAndroidAppLinks public constructor(
    public val googlePlay: String? = null,
    public val amazonAppstore: String? = null,
    public val samsungGalaxyStore: String? = null,
    public val microsoftStore: String? = null,
    public val fdroid: String? = null,
    public val direct: String? = null,
)

public data class HomeBaseInfoIosAppLinks public constructor(
    public val appStore: String? = null,
)

public data class HomeBaseInfoWebLinks public constructor(
    public val direct: String? = null,
)

public data class HomeBaseInfoDesktopAppLinks public constructor(
    public val direct: String? = null,
)