package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Fully qualified reference to a resource/object under authorization.
 *
 * Consists of a [namespace] and an [objectId]. This is the "object" in
 * a permission check: "subject can permission on reference".
 */
public data class ObjectRef public constructor(
    public val namespace: Namespace,
    public val objectId: ObjectId,
) {

    /**
     * String form "namespace:objectId" (e.g., "sticky_note:n1").
     * Useful for logging and serialization; avoid parsing where typed APIs exist.
     */
    public val value: String
        get() = "$namespace:$objectId"
}