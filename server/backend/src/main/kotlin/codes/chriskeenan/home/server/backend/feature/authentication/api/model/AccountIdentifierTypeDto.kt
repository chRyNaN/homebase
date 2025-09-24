package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class AccountIdentifierTypeDto {

    @SerialName(value = "email")
    EMAIL,

    @SerialName(value = "phone")
    PHONE,

    @SerialName(value = "username")
    USERNAME
}