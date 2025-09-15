package codes.chriskeenan.home.shared.port.network.model.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class ListKind {
    @SerialName("bulleted")
    BULLETED,

    @SerialName("numbered")
    NUMBERED
}
