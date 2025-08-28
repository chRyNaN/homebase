package codes.chriskeenan.home.client.app.shared.feature.list.data.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText
import kotlinx.serialization.json.JsonElement

public data class ListColumn public constructor(
    public val id: String,
    public val boardId: String,
    public val name: String,
    public val description: RichText? = null,
    // Jira-like lexicographic order key. Clients can compute new keys or use the move API.
    public val orderKey: String,
    public val wipLimit: Int? = null,
    public val visibility: ListColumnVisibility = ListColumnVisibility.ALWAYS_VISIBLE,
    public val metadata: Map<String, JsonElement>? = null
)