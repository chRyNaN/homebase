package codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents usage statistics for a node, providing information about user counts and content activity.
 *
 * @property users Details about the users of the node, such as total users and active users.
 * @property localPosts The total number of public or local posts on the node. This is optional and may be null.
 * @property localComments The total number of public or local comments on the node. This is optional and may be null.
 */
@Serializable
public data class Usage public constructor(
    @SerialName(value = "users") public val users: Users? = null,
    @SerialName(value = "localPosts") public val localPosts: Long? = null,
    @SerialName(value = "localComments") public val localComments: Long? = null
)