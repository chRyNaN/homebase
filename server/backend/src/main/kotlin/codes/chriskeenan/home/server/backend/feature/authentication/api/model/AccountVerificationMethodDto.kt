package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class AccountVerificationMethodDto {

    @SerialName(value = "email_link")
    EMAIL_LINK,

    @SerialName(value = "sms_otp")
    SMS_OTP,

    @SerialName(value = "totp")
    TOTP,

    @SerialName(value = "passkey")
    PASSKEY_ASSERTION,

    @SerialName(value = "admin_override")
    ADMIN_OVERRIDE,

    @SerialName(value = "other")
    OTHER
}