package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Schema for a resource [Namespace].
 *
 * Declares:
 * - [relations]: base relations that may be stored as [RelationTuple] for objects in this namespace.
 * - [permissions]: computed permissions and their [RewriteExpression] definitions.
 *
 * During a permission check, the engine loads the appropriate [NamespaceDefinition]
 * for the object's [Namespace] and evaluates the permission's rewrite expression.
 */
public data class NamespaceDefinition public constructor(
    public val namespace: Namespace,
    public val relations: Set<Relation>,
    // permissions map to rewrite expressions (computed relations)
    public val permissions: Map<Permission, RewriteExpression>,
)