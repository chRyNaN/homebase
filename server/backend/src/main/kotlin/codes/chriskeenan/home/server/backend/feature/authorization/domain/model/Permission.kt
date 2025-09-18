package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Names a computed relation (permission) in a [NamespaceDefinition].
 *
 * Permissions are not stored directly; instead they are defined by [RewriteExpression] over relations.
 * Examples: Permission("view"), Permission("edit"), Permission("delete").
 */
@JvmInline
public value class Permission public constructor(
    public val value: String
)