package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Intermediate value produced by DSL-like composition:
 * (subject can permission) on reference => [PermissionQuery].
 */
public data class SubjectWithPermission public constructor(
    public val subject: Subject,
    public val permission: Permission,
)

/**
 * Attaches a [Permission] to a [Subject].
 *
 * Example:
 * val Edit = Permission("edit")
 * val s = Subject(Namespace("user"), ObjectId("u1"))
 * val sp = s can Edit
 */
public infix fun Subject.can(permission: Permission): SubjectWithPermission =
    SubjectWithPermission(
        subject = this,
        permission = permission
    )

/**
 * Finalizes a [PermissionQuery] from a [SubjectWithPermission] and an [ObjectRef].
 *
 * Example:
 * val q = (s can Edit) on ObjectRef(Namespace("sticky_note"), ObjectId("n1"))
 */
public infix fun SubjectWithPermission.on(reference: ObjectRef): PermissionQuery =
    PermissionQuery(
        subject = subject,
        permission = permission,
        reference = reference
    )