package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Names a base relation in a [NamespaceDefinition].
 *
 * Relations are the stored edges in your authorization graph (e.g., "owner", "editor", "member", "parent").
 * They appear:
 * - As the relation of a [RelationTuple]
 * - In rewrite expressions (e.g., [RewriteExpression.This], [RewriteExpression.TupleToUserset])
 */
@JvmInline
public value class Relation public constructor(
    public val value: String
)