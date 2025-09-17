package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * A stored relation "tuple": reference#relation contains subject.
 *
 * This is the fundamental fact the authorization engine evaluates against when
 * resolving permissions. Examples:
 * - sticky_note:n1 owner user:u1
 * - container:c1 member user:u2
 * - sticky_note:n1 viewer org:1#member
 */
public data class RelationTuple public constructor(
    public val reference: ObjectRef,
    public val relation: Relation,
    public val subject: Subject
)