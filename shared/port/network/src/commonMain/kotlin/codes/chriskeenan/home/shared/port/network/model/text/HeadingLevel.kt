package codes.chriskeenan.home.shared.port.network.model.text

import kotlinx.serialization.SerialName

public enum class HeadingLevel {
    @SerialName("h1")
    H1,

    @SerialName("h2")
    H2,

    @SerialName("h3")
    H3,

    @SerialName("h4")
    H4,

    @SerialName("h5")
    H5,

    @SerialName("h6")
    H6
}