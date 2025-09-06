package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NodeInfoLink public constructor(
    @SerialName(value = "rel") public val rel: String,
    @SerialName(value = "href") public val href: String
)