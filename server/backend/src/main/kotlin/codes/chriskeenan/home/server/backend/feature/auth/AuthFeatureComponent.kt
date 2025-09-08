package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.app.di.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.FeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.auth.data.DefaultWebAuthnCredentialRepository
import codes.chriskeenan.home.server.backend.feature.auth.data.repository.WebAuthnCredentialRepository
import codes.chriskeenan.home.server.backend.feature.auth.data.repository.SqlDelightWebAuthnCredentialRepository
import com.yubico.webauthn.CredentialRepository
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FeatureScoped
internal abstract class AuthFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<AuthFeature>() {

    abstract override val feature: AuthFeature

    @Provides
    @FeatureScoped
    internal fun provideWebAuthnCredentialRepository(
        repository: DefaultWebAuthnCredentialRepository
    ): CredentialRepository = repository

    @Provides
    @FeatureScoped
    internal fun bindWebAuthnCredentialRepository(
        impl: SqlDelightWebAuthnCredentialRepository
    ): WebAuthnCredentialRepository = impl

    internal companion object
}

internal fun AuthFeatureComponent.Companion.create(
    application: Application
): AuthFeatureComponent = AuthFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)