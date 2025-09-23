package codes.chriskeenan.home.server.backend.feature.auth.domain.model

public enum class AccountVerificationStatus {
    UNVERIFIED,
    PENDING,
    VERIFIED,
    REVOKED,
    EXPIRED
}