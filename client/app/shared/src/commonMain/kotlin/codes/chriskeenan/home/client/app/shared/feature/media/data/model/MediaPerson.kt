package codes.chriskeenan.home.client.app.shared.feature.media.data.model

public data class MediaPerson public constructor(
    public val id: String? = null,
    public val name: String,
    // e.g., "Director", "Writer", "Actor"
    public val role: String? = null,
    public val type: String? = null,
    public val image: String? = null
)