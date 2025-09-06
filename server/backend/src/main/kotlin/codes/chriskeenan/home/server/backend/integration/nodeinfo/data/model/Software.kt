package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents metadata about the software running on a particular node or server.
 *
 * @property name The name of the software (lowercase identifier is common practice).
 * @property version The version string of the software.
 * @property repository The optional repository URL where the software's source code or binaries may be found.
 * @property homepage The optional homepage URL for the software.
 */
@Serializable
public data class Software public constructor(
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "version") public val version: String,
    @SerialName(value = "repository") public val repository: String? = null,
    @SerialName(value = "homepage") public val homepage: String? = null
)