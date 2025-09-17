package codes.chriskeenan.home.server.backend.feature.authorization.domain.repository

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectRef
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Relation
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.RewriteExpression
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject

/**
 * Read-side tuple repository abstraction (PDP inputs).
 *
 * The authorization engine uses this to:
 * - Test direct membership of a subject in a relation on an object ([contains]).
 * - Traverse relation edges for inheritance ([relatedObjects]) used by [RewriteExpression.TupleToUserset].
 *
 * Implementations may query a database or in-memory indexes.
 */
public interface RelationTupleRepository {

    /**
     * Returns true if there exists a [RelationTuple] with the given [reference], [relation], and [subject].
     *
     * Semantics:
     * - For [Subject.Concrete], matches tuples with a concrete subject.
     * - For [Subject.Set], matches tuples whose subject is exactly the same userset.
     */
    public suspend fun contains(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    ): Boolean

    // Objects reachable by tuple relation (for tuple-to-userset)
    // Example: for repo:1 parent -> org:1, return [org:1]
    /**
     * Returns parent/related objects reachable from [reference] via the given tuple relation.
     *
     * Used to implement [RewriteExpression.TupleToUserset]: for each returned parent object,
     * the engine evaluates the userset relation on that parent.
     */
    public suspend fun relatedObjects(
        reference: ObjectRef,
        tuple: Relation
    ): List<ObjectRef>

    // Users in a userset: object#relation -> subjects (optional; can be derived via 'contains' scans if needed)
    // suspend fun usersInUserset(`object`: ObjectRef, relation: String): Sequence<Principal>

    public companion object
}