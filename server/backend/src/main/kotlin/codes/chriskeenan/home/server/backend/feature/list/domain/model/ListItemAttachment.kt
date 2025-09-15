package codes.chriskeenan.home.server.backend.feature.list.domain.model

public data class ListItemAttachment public constructor(
    public val uri: String,
    public val mimeType: String,
    public val name: String? = null,
)