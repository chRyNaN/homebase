package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents third-party services that a node can interact with, including inbound and outbound services.
 *
 * @property inbound A list of third-party service names from which the node can accept data.
 * @property outbound A list of third-party service names to which the node can send data.
 */
@Serializable
public data class Services public constructor(
    @SerialName(value = "inbound") public val inbound: List<String> = emptyList(),
    @SerialName(value = "outbound") public val outbound: List<String> = emptyList()
)