package codes.chriskeenan.home.server.backend.feature.authorization

import codes.chriskeenan.home.server.backend.app.di.component.BackendFeatureComponent
import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.BackendFeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.NamespaceRegistry
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.RelationTupleRepository
import codes.chriskeenan.home.server.backend.feature.authorization.domain.service.AuthorizationService
import codes.chriskeenan.home.server.backend.feature.authorization.domain.service.LocalAuthorizationService
import codes.chriskeenan.home.server.backend.feature.users.create
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@BackendFeatureScoped
internal abstract class AuthorizationFeatureComponent internal constructor(
    private val applicationComponent: BackendApplicationDependencies,
) : BackendFeatureComponent<AuthorizationFeature>() {

    abstract override val feature: AuthorizationFeature

    @Provides
    @BackendFeatureScoped
    internal fun provideAuthorizationService(
        tupleRepository: RelationTupleRepository,
        namespaceRegistry: NamespaceRegistry,
    ): AuthorizationService = LocalAuthorizationService(
        tuples = tupleRepository,
        namespaces = namespaceRegistry,
    )

    internal companion object
}

internal fun AuthorizationFeatureComponent.Companion.create(
    application: Application
): AuthorizationFeatureComponent = AuthorizationFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies,
)