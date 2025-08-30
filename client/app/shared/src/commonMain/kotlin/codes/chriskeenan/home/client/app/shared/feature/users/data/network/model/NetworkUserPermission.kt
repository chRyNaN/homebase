package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class NetworkUserPermission public constructor(
    public val value: String
)