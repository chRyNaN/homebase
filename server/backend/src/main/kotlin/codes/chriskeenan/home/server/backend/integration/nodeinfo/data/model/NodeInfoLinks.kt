package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NodeInfoLinks public constructor(
    @SerialName(value = "links") public val links: List<NodeInfoLink> = emptyList(),
)