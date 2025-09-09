package codes.chriskeenan.home.server.backend.feature.users

import codes.chriskeenan.home.server.backend.app.di.dependency.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.scope.FeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component

@Component
@FeatureScoped
internal abstract class UsersFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<UsersFeature>() {

    abstract override val feature: UsersFeature

    internal companion object
}

internal fun UsersFeatureComponent.Companion.create(
    application: Application
): UsersFeatureComponent = UsersFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies,
)