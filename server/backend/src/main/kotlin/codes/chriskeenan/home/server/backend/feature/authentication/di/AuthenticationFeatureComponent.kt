package codes.chriskeenan.home.server.backend.feature.authentication.di

import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.BackendFeatureComponent
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.authentication.AuthenticationFeature
import codes.chriskeenan.home.server.backend.feature.authentication.create
import codes.chriskeenan.home.server.backend.feature.authentication.domain.repository.WebAuthnCredentialRepository
import codes.chriskeenan.home.server.backend.feature.authentication.data.source.WebAuthnCredentialDatabaseSource
import codes.chriskeenan.home.server.backend.feature.authentication.data.DefaultWebAuthnCredentialRepository
import com.yubico.webauthn.CredentialRepository
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@AuthenticationFeatureScoped
internal abstract class AuthenticationFeatureComponent internal constructor(
    @Component internal val applicationDependencies: BackendApplicationDependencies
) : BackendFeatureComponent<AuthenticationFeature>() {

    abstract override val feature: AuthenticationFeature

    @Provides
    @AuthenticationFeatureScoped
    internal fun provideWebAuthnCredentialRepository(
        repository: DefaultWebAuthnCredentialRepository
    ): CredentialRepository = repository

    @Provides
    @AuthenticationFeatureScoped
    internal fun provideWebAuthnCredentialRepository(
        source: WebAuthnCredentialDatabaseSource
    ): WebAuthnCredentialRepository = source

    internal companion object Companion
}

internal fun AuthenticationFeatureComponent.Companion.create(
    application: Application
): AuthenticationFeatureComponent = AuthenticationFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)