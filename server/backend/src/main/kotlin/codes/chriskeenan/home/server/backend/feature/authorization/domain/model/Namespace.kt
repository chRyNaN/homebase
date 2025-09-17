package codes.chriskeenan.home.server.backend.feature.authorization.domain.model

import codes.chriskeenan.home.server.backend.feature.authorization.domain.NamespaceDefinition

/**
 * Identifies a resource "namespace" (also called a resource type).
 *
 * Examples:
 * - Namespace("sticky_note")
 * - Namespace("container")
 * - Namespace("user") for identity subjects
 *
 * A namespace scopes relations and permissions in [NamespaceDefinition].
 * The value class provides type-safety over plain strings.
 */
@JvmInline
public value class Namespace public constructor(
    public val value: String
)