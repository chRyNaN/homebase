package codes.chriskeenan.home.client.app.shared.feature.media.data.model

public data class MediaImageSet public constructor(
    // Full URLs the client can load directly
    public val primary: String? = null,
    public val backdrop: String? = null,
    public val banner: String? = null,
    public val logo: String? = null,
    public val thumb: String? = null
)