package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class ResidencyStatusDto {
    @SerialName("resident")
    RESIDENT,

    @SerialName("non_resident")
    NON_RESIDENT,

    @SerialName("unknown")
    UNKNOWN,
}