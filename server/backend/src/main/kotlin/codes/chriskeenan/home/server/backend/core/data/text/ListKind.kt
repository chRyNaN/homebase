package codes.chriskeenan.home.server.backend.core.data.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class ListKind {
    @SerialName("bulleted")
    BULLETED,

    @SerialName("numbered")
    NUMBERED
}
