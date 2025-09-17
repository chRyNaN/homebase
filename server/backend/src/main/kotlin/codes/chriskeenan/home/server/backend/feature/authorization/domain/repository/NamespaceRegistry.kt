package codes.chriskeenan.home.server.backend.feature.authorization.domain.repository

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Namespace
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.NamespaceDefinition

/**
 * Lookup service for namespace schemas.
 *
 * Implementations may load from in-memory maps, configuration files, or a database.
 * The result governs how permissions are interpreted for objects in the namespace.
 */
public interface NamespaceRegistry {

    /**
     * Returns the [NamespaceDefinition] for the given [namespace], or null if unknown.
     */
    public suspend fun get(namespace: Namespace): NamespaceDefinition?

    public companion object
}