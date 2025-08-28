package codes.chriskeenan.home.client.app.shared.feature.media.data.model

public data class Chapter public constructor(
    public val startTicks: Long,
    public val endTicks: Long? = null,
    public val name: String? = null,
    public val image: String? = null
)