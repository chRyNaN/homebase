package codes.chriskeenan.home.shared.contract

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

@JvmInline
@Serializable
public value class HexColor public constructor(
    public val value: String,
)