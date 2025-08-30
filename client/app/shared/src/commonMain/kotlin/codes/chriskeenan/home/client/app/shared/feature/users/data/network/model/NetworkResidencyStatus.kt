package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkResidencyStatus {
    @SerialName("resident")
    RESIDENT,

    @SerialName("non_resident")
    NON_RESIDENT,

    @SerialName("unknown")
    UNKNOWN,
}