package codes.chriskeenan.home.server.backend.feature.auth

import codes.chriskeenan.home.server.backend.app.di.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.FeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component

@Component
@FeatureScoped
internal abstract class AuthFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<AuthFeature>() {

    abstract override val feature: AuthFeature

    internal companion object
}

internal fun AuthFeatureComponent.Companion.create(
    application: Application
): AuthFeatureComponent = AuthFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)