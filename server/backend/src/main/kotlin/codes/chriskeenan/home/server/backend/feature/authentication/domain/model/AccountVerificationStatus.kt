package codes.chriskeenan.home.server.backend.feature.authentication.domain.model

public enum class AccountVerificationStatus {
    UNVERIFIED,
    PENDING,
    VERIFIED,
    REVOKED,
    EXPIRED
}