package codes.chriskeenan.home.server.backend.feature.list.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkListItemResolution {
    @SerialName("success")
    SUCCESS,

    @SerialName("canceled")
    CANCELED,

    @SerialName("failed")
    FAILED,

    @SerialName("duplicate")
    DUPLICATE,

    @SerialName("wont_do")
    WONT_DO,

    @SerialName("rejected")
    REJECTED,

    @SerialName("unresolved")
    UNRESOLVED,

    @SerialName("unknown")
    UNKNOWN,
}