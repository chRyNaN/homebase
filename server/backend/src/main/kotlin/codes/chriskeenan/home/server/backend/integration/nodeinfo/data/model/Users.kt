package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents user statistics for a node, detailing the total number of users and their recent activity.
 *
 * @property total The total number of users on the node. This value is optional and may be null.
 * @property activeHalfyear The number of users active in the past six months. This value is optional and may be null.
 * @property activeMonth The number of users active in the past month. This value is optional and may be null.
 */
@Serializable
public data class Users public constructor(
    @SerialName(value = "total") public val total: Long? = null,
    @SerialName(value = "activeHalfyear") public val activeHalfyear: Long? = null,
    @SerialName(value = "activeMonth") public val activeMonth: Long? = null
)