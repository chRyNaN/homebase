package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Subject (also called "actor" or "principal") in permission checks.
 *
 * There are two forms:
 * - [Concrete]: a concrete identity in some identity namespace (e.g., user:123, service:abc).
 * - [Set]: a "userset" referencing a relation on another object (e.g., org:1#member).
 *
 * The string representation matches "ns:id" or "ns:id#relation".
 */
public sealed interface Subject {

    /**
     * Canonical string representation:
     * - Concrete: "ns:id"
     * - Set: "ns:id#relation"
     */
    public val value: String

    /**
     * Concrete identity subject such as "user:123" or "service:alpha".
     *
     * Backed by an [ObjectRef] pointing at the identity namespace and id.
     */
    public data class Concrete public constructor(
        public val reference: ObjectRef
    ) : Subject {

        override val value: String
            get() = reference.value
    }

    /**
     * Userset subject such as "org:1#member": the set of subjects that are in [relation]
     * on the given [reference] object.
     *
     * Often used for group/role membership and hierarchical inheritance.
     */
    public data class Set public constructor(
        public val reference: ObjectRef,
        public val relation: Relation
    ) : Subject {

        override val value: String
            get() = "${reference.value}#$relation"
    }
}

/**
 * Parses a subject from its canonical string form:
 * - "ns:id" => [Subject.Concrete]
 * - "ns:id#relation" => [Subject.Set]
 *
 * Prefer typed constructors in application code:
 * - Subject(Namespace("user"), ObjectId("u1"))
 * - UserSet(Namespace("org"), ObjectId("1"), Relation("member"))
 *
 * @throws IllegalArgumentException if the input is not in the accepted form.
 */
public fun Subject(value: String): Subject {
    var separatorIndex: Int = -1
    var relationIndex: Int = -1

    for (i in value.indices) {
        val char = value[i]

        when (char) {
            ':' if separatorIndex == -1 -> separatorIndex = i
            '#' -> relationIndex = i
        }
    }

    if (separatorIndex == -1) {
        throw IllegalArgumentException("Invalid subject value: $value")
    }

    val namespace = Namespace(value.take(separatorIndex))
    val objectId = ObjectId(
        value.substring(
            separatorIndex + 1,
            relationIndex.takeIf { it != -1 } ?: value.length
        )
    )

    return if (relationIndex != -1) {
        Subject.Set(
            reference = ObjectRef(
                namespace = namespace,
                objectId = objectId,
            ),
            relation = Relation(value.substring(relationIndex + 1))
        )
    } else {
        Subject.Concrete(
            reference = ObjectRef(
                namespace = namespace,
                objectId = objectId,
            ),
        )
    }
}

/**
 * Constructs a [Subject.Concrete] from typed components.
 *
 * Example:
 * Subject(Namespace("user"), ObjectId("u1")) // user:u1
 */
@Suppress("FunctionName")
public fun Subject(
    namespace: Namespace,
    objectId: ObjectId
): Subject.Concrete = Subject.Concrete(
    reference = ObjectRef(
        namespace = namespace,
        objectId = objectId
    )
)

/**
 * Constructs a [Subject.Set] (userset) from typed components.
 *
 * Example:
 * UserSet(Namespace("org"), ObjectId("1"), Relation("member")) // org:1#member
 */
@Suppress("FunctionName")
public fun UserSet(
    namespace: Namespace,
    objectId: ObjectId,
    relation: Relation
): Subject.Set = Subject.Set(
    reference = ObjectRef(
        namespace = namespace,
        objectId = objectId
    ),
    relation = relation,
)