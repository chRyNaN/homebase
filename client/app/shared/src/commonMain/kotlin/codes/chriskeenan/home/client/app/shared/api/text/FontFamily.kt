package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class FontFamily {

    @SerialName(value = "system_default")
    SystemDefault,

    @SerialName(value = "sans_serif")
    SansSerif,

    @SerialName(value = "serif")
    Serif,

    @SerialName(value = "monospace")
    Monospace,

    @SerialName(value = "cursive")
    Cursive,
}