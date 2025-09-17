package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

import codes.chriskeenan.home.server.backend.feature.authorization.domain.NamespaceDefinition

/**
 * A rewrite expression that defines how a computed [Permission] is evaluated.
 *
 * The evaluator answers "subject ∈ reference#permission?" by recursively
 * evaluating a [RewriteExpression] from the [NamespaceDefinition] of the
 * reference's [Namespace].
 *
 * The operators mirror Zanzibar/Keto:
 * - [This]: direct membership in a base relation on the current object.
 * - [TupleToUserset]: follow an edge (tuple relation) to related parent object(s) and
 *   evaluate membership in a relation on those parents.
 * - [Union], [Intersection], [Exclusion]: set operations combining sub-expressions.
 */
public sealed interface RewriteExpression {

    /**
     * Direct membership: true if there exists a [RelationTuple] (reference, [relation], subject).
     */
    public data class This public constructor(
        public val relation: Relation
    ) : RewriteExpression

    /**
     * Inheritance/containment step:
     * - Follow [tuple] on the current [ObjectRef] to zero or more parent objects.
     * - On each parent, test membership in [userset] for the same subject.
     *
     * Example:
     * view = viewer ∪ editor ∪ owner ∪ TupleToUserset(parent, member)
     * Where "parent" yields a container object, and "member" is checked on that container.
     */
    public data class TupleToUserset public constructor(
        public val tuple: Relation,
        public val userset: Relation
    ) : RewriteExpression

    /**
     * Logical OR over child expressions: allowed if any child is true.
     */
    public data class Union public constructor(
        public val children: List<RewriteExpression>
    ) : RewriteExpression

    /**
     * Logical AND over child expressions: allowed only if all children are true.
     */
    public data class Intersection public constructor(
        public val children: List<RewriteExpression>
    ) : RewriteExpression

    /**
     * Set difference: allowed if [base] is true and [subtract] is false.
     */
    public data class Exclusion public constructor(
        public val base: RewriteExpression,
        public val subtract: RewriteExpression
    ) : RewriteExpression
}