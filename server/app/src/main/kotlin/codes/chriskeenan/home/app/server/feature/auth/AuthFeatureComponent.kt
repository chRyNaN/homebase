package codes.chriskeenan.home.app.server.feature.auth

import codes.chriskeenan.home.app.server.di.ApplicationDependencies
import codes.chriskeenan.home.app.server.di.FeatureComponent
import codes.chriskeenan.home.app.server.di.FeatureScoped
import codes.chriskeenan.home.app.server.plugin.applicationDependencies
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