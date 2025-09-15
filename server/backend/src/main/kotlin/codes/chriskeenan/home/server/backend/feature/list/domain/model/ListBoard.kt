package codes.chriskeenan.home.server.backend.feature.list.domain.model

import codes.chriskeenan.home.shared.port.network.model.text.RichText
import kotlinx.datetime.Instant
import kotlinx.serialization.json.JsonElement

public data class ListBoard public constructor(
    public val id: String,
    public val title: String,
    public val description: RichText? = null,
    public val icon: String? = null,
    public val style: ListStyle = ListStyle.CHECKLIST,
    public val columns: List<ListColumn> = emptyList(),
    public val ownerUserId: String? = null,
    public val members: List<ListMember> = emptyList(),
    public val created: Instant? = null,
    public val updated: Instant? = null,
    public val metadata: Map<String, JsonElement>? = null,
)