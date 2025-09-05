package codes.chriskeenan.home.server.backend.feature.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Represents metadata and status information about a server or node, adhering to the NodeInfo schema.
 *
 * @property version The schema version for the NodeInfo, usually in "major.minor" format (e.g., "2.1").
 * @property software Metadata describing the software running on this node, including name and version.
 * @property protocols A list of protocol identifiers supported by this node (e.g., "activitypub", "diaspora").
 * @property services Information about third-party services this node can interact with, including inbound and outbound services.
 * @property openRegistrations A flag indicating whether registrations are open for new users on the node.
 * @property usage Optional usage statistics, providing details about user counts and content activity on the node.
 * @property metadata Arbitrary additional metadata, specific to the software or ecosystem, provided as key-value pairs.
 */
@Serializable
public data class NodeInfo public constructor(
    @SerialName(value = "version") public val version: String = "2.1",
    @SerialName(value = "software") public val software: Software,
    @SerialName(value = "protocols") public val protocols: List<String> = emptyList(),
    @SerialName(value = "services") public val services: Services = Services(),
    @SerialName(value = "openRegistrations") public val openRegistrations: Boolean = false,
    @SerialName(value = "usage") public val usage: Usage? = null,
    @SerialName(value = "metadata") public val metadata: HomeBaseNodeInfoMetadata? = null,
)