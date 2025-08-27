package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class ListKind {
    @SerialName("bulleted")
    BULLETED,

    @SerialName("numbered")
    NUMBERED
}
