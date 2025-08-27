package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
public sealed class TextColor

@Serializable
@SerialName(value = "argb")
public data class ArgbTextColor public constructor(
    public val value: Int
) : TextColor()

@Serializable
@SerialName(value = "rgba_int")
public class RgbaIntTextColor public constructor(
    @SerialName(value = "red") public val red: Int,
    @SerialName(value = "green") public val green: Int,
    @SerialName(value = "blue") public val blue: Int,
    @SerialName(value = "alpha") public val alpha: Float
) : TextColor()

@Serializable
@SerialName(value = "rgba_float")
public class RgbaFloatTextColor public constructor(
    @SerialName(value = "red") public val red: Float,
    @SerialName(value = "green") public val green: Float,
    @SerialName(value = "blue") public val blue: Float,
    @SerialName(value = "alpha") public val alpha: Float
) : TextColor()

@Serializable
@SerialName(value = "ulong")
public data class ULongTextColor public constructor(
    public val value: ULong
) : TextColor()