package codes.chriskeenan.home.server.backend.feature.authorization.data.source

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Namespace
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.NamespaceDefinition
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.NamespaceRegistry
import me.tatarka.inject.annotations.Inject

internal class DefaultNamespaceRegistry @Inject internal constructor(

) : NamespaceRegistry {

    override suspend fun get(namespace: Namespace): NamespaceDefinition? {
        TODO("Not yet implemented")
    }
}