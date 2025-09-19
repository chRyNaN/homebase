package codes.chriskeenan.home.client.library.media.model

public interface RouteInfo {

    public val id: String
    public val name: String
    public val description: String?
    public val iconUri: String?
    public val isEnabled: Boolean
    public val isSelected: Boolean
    public val isDefault: Boolean
    public val isRemoteSupported: Boolean
    public val connectionState: ConnectionState
    public val playbackSource: PlaybackSource
    public val deviceType: DeviceType
    public val volumeHandling: VolumeHandling
    public val volume: Int
    public val maxVolume: Int
}