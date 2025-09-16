package codes.chriskeenan.home.server.backend.core.api.model

import kotlinx.serialization.Serializable

@Serializable
@JvmInline
public value class HexColor public constructor(
    public val value: String
)