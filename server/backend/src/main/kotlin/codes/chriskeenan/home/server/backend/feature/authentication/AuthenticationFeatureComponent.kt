package codes.chriskeenan.home.server.backend.feature.authentication

import codes.chriskeenan.home.server.backend.app.di.dependency.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.scope.FeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.auth.create
import codes.chriskeenan.home.server.backend.feature.authentication.domain.repository.WebAuthnCredentialRepository
import codes.chriskeenan.home.server.backend.feature.authentication.data.source.WebAuthnCredentialDatabaseSource
import codes.chriskeenan.home.server.backend.feature.authentication.data.DefaultWebAuthnCredentialRepository
import com.yubico.webauthn.CredentialRepository
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FeatureScoped
internal abstract class AuthenticationFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<AuthenticationFeature>() {

    abstract override val feature: AuthenticationFeature

    @Provides
    @FeatureScoped
    internal fun provideWebAuthnCredentialRepository(
        repository: DefaultWebAuthnCredentialRepository
    ): CredentialRepository = repository

    @Provides
    @FeatureScoped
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