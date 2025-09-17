package codes.chriskeenan.home.server.backend.feature.authorization.domain.service

import codes.chriskeenan.home.server.backend.feature.authorization.domain.exception.UnauthorizedException
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Decision
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.DecisionSet
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.PermissionQuery
import kotlin.coroutines.cancellation.CancellationException

/**
 * Policy Decision Point (PDP) interface for permission checks.
 *
 * Core operations:
 * - [check]: evaluate a single [PermissionQuery] and return a [Decision].
 * - [checkAll]: convenience to evaluate multiple queries.
 * - [allowed]: predicate variant of [check].
 * - [require]: throws [UnauthorizedException] if the check denies access.
 *
 * The PDP is transport-agnostic and should be invoked by application services or route decorators.
 */
public interface AuthorizationService {

    /**
     * Evaluate a single permission query according to the namespace's rewrite definition.
     */
    public suspend fun check(
        query: PermissionQuery
    ): Decision

    /**
     * Evaluate multiple permission queries. Default implementation iterates [check].
     * Implementations may override with batching optimizations.
     */
    public suspend fun checkAll(
        queries: Iterable<PermissionQuery>
    ): DecisionSet = DecisionSet(
        results = queries.associateWith {
            check(it)
        }
    )

    /**
     * Convenience predicate: returns true if [check] allows the query.
     */
    public suspend fun allowed(query: PermissionQuery): Boolean =
        check(query).allowed

    /**
     * Enforce authorization for the given [query]: throws [UnauthorizedException] on denial.
     *
     * Recommended usage: wrap application use-cases with this call rather than branching in routes.
     */
    @Throws(UnauthorizedException::class, CancellationException::class)
    public suspend fun require(
        query: PermissionQuery
    ) {
        val decision = check(query)

        if (!decision.allowed) {
            throw UnauthorizedException(message = decision.reason ?: "Forbidden")
        }
    }

    public companion object
}