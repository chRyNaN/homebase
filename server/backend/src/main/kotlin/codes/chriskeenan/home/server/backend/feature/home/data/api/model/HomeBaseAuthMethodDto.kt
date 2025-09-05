package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class HomeBaseAuthMethodDto public constructor(
    public val value: String,
)