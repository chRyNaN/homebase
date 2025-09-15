package codes.chriskeenan.home.server.backend.feature.list.data.model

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