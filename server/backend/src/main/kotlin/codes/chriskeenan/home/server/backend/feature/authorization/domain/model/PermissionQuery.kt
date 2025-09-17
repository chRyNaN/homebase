package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * A single permission check request.
 *
 * - [subject]: who is acting (concrete or userset subject).
 * - [permission]: computed permission name to evaluate.
 * - [reference]: the target object to evaluate against.
 * - [context]: optional request-time attributes for caveated checks.
 */
public data class PermissionQuery public constructor(
    public val subject: Subject,
    public val permission: Permission,      // permission name (computed relation)
    public val reference: ObjectRef,
    public val context: Context = emptyMap(),
)