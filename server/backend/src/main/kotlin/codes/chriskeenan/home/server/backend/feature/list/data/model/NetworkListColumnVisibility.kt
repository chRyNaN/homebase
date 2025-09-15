package codes.chriskeenan.home.server.backend.feature.list.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkListColumnVisibility {
    @SerialName("always_visible")
    ALWAYS_VISIBLE,

    @SerialName("hidden_by_default")
    HIDDEN_BY_DEFAULT,
}