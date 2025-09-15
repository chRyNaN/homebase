package codes.chriskeenan.home.server.backend.feature.list.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkListStyle {
    @SerialName("shopping")
    SHOPPING,

    @SerialName("checklist")
    CHECKLIST,

    @SerialName("kanban")
    KANBAN
}