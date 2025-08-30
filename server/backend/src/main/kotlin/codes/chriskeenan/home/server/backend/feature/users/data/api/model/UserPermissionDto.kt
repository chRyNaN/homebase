package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class UserPermissionDto public constructor(
    public val value: String
)