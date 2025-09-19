package codes.chriskeenan.home.client.library.media.model

public data class ProviderInfo public constructor(
    public val packageName: String,
    public val className: String? = null,
    public val routes: List<RouteInfo> = emptyList()
)