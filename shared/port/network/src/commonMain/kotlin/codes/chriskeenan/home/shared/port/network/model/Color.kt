package codes.chriskeenan.home.shared.port.network.model

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

@JvmInline
@Serializable
public value class Color public constructor(
    public val value: String,
)