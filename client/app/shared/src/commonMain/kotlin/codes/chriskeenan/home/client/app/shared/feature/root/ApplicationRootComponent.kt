package codes.chriskeenan.home.client.app.shared.feature.root

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.FeatureComponent
import codes.chriskeenan.home.client.app.shared.di.FeatureScoped
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.navigation.DefaultNavigationItemProvider
import codes.chriskeenan.home.client.app.shared.navigation.NavigationItemProvider
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
internal abstract class ApplicationRootComponent internal constructor(
    @Component val applicationComponent: ApplicationComponent,
    @Component val presentationComponent: PresentationComponent,
    @get:Provides val navController: NavHostController
) : FeatureComponent<ApplicationRootViewModel.Factory>() {

    @Provides
    @FeatureScoped
    fun provideNavigationItemProvider(provider: DefaultNavigationItemProvider): NavigationItemProvider = provider

    companion object
}

internal expect fun ApplicationRootComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): ApplicationRootComponent

@Composable
internal fun rememberApplicationRootComponent(
    navController: NavHostController,
): ApplicationRootComponent {
    val applicationComponent = LocalApplicationComponent.current
    val presentationComponent = LocalPresentationComponent.current

    return remember(applicationComponent, presentationComponent, navController) {
        ApplicationRootComponent.create(
            applicationComponent = applicationComponent,
            presentationComponent = presentationComponent,
            navController = navController,
        )
    }
}