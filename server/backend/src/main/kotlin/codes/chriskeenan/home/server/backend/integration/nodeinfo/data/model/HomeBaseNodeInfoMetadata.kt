package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeBaseNodeInfoMetadata public constructor(
    @SerialName(value = "base") public val base: String,
    @SerialName(value = "endpoints") public val endpoints: List<HomeBaseNodeInfoMetadataEndpoint> = emptyList(),
    @SerialName(value = "version") public val version: String,
)

@Serializable
public data class HomeBaseNodeInfoMetadataEndpoint public constructor(
    @SerialName(value = "value") public val value: String,
    @SerialName(value = "name") public val name: String? = null,
)