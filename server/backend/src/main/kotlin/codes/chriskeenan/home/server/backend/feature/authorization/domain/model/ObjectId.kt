package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

/**
 * Identifies a specific object within a [Namespace].
 *
 * Examples:
 * - ObjectId("n1") for sticky_note:n1
 * - ObjectId("c1") for container:c1
 *
 * Treat as an opaque identifier; the authorization model does not infer semantics from its content.
 */
@JvmInline
public value class ObjectId public constructor(
    public val value: String
)