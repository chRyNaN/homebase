package codes.chriskeenan.home.server.backend.feature.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeBaseNodeInfoMetadata public constructor(
    @SerialName(value = "base") public val base: String,
    @SerialName(value = "endpoints") public val endpoints: HomeBaseNodeInfoMetadataEndpoints,
    @SerialName(value = "version") public val version: String,
)

@Serializable
public data class HomeBaseNodeInfoMetadataEndpoints public constructor(
    @SerialName(value = "info") public val info: String,
)