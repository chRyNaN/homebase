package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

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