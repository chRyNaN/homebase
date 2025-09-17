package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * A batch of permission check results keyed by their original [PermissionQuery].
 *
 * Implements [Map] for convenient lookup, and exposes [decisions] preserving only values.
 */
public data class DecisionSet public constructor(
    public val results: Map<PermissionQuery, Decision>,
) : Map<PermissionQuery, Decision> by results {

    /**
     * Convenience accessor to the list of [Decision] values in this set.
     */
    public val decisions: List<Decision> = results.values.toList()
}