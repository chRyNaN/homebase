package codes.chriskeenan.home.server.backend.feature.auth.domain.model

public enum class AccountVerificationMethod {
    EMAIL_LINK,
    SMS_OTP,
    TOTP,
    PASSKEY_ASSERTION,
    ADMIN_OVERRIDE,
    OTHER
}