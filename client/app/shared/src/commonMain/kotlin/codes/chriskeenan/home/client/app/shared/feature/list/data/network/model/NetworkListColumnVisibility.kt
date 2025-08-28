package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkListColumnVisibility {
    @SerialName("always_visible")
    ALWAYS_VISIBLE,

    @SerialName("hidden_by_default")
    HIDDEN_BY_DEFAULT,
}