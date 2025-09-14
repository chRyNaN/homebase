package codes.chriskeenan.home.server.backend.feature.push.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class PushRegistrationStatus {

    @SerialName(value = "active")
    ACTIVE,

    @SerialName(value = "disabled")
    DISABLED,
}