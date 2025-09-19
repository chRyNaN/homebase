package codes.chriskeenan.home.client.library.media.model

public data class DeviceVolume public constructor(
    public val minVolume: Int,
    public val maxVolume: Int,
    public val volume: Int,
    public val isMuted: Boolean
)