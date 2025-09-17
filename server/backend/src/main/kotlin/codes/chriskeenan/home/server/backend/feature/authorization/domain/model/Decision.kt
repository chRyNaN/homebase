package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Result of a permission check.
 *
 * - [allowed]: true if the rewrite expression evaluated to true.
 * - [reason]: optional diagnostic message for denials (implementation-defined).
 */
public data class Decision public constructor(
    public val allowed: Boolean,
    public val reason: String? = null,
)