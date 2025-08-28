package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkListItemPhase {
    @SerialName("not_started")
    NOT_STARTED,

    @SerialName("in_progress")
    IN_PROGRESS,

    @SerialName("paused")
    PAUSED,

    @SerialName("completed")
    COMPLETED,
}