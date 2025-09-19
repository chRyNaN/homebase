package codes.chriskeenan.home.client.library.media.model

public sealed class MediaRouterEvent {

    public data class RouteSelected(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class RouteUnselected(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class RouteAdded(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class RouteRemoved(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class RouteChanged(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class RouteVolumeChanged(public val routeInfo: RouteInfo) : MediaRouterEvent()

    public data class ProviderAdded(public val providerInfo: ProviderInfo) : MediaRouterEvent()

    public data class ProviderRemoved(public val providerInfo: ProviderInfo) : MediaRouterEvent()

    public data class ProviderChanged(public val providerInfo: ProviderInfo) : MediaRouterEvent()
}