package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureScoped
import codes.chriskeenan.home.server.frontend.di.LocalFrontendApplicationComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FrontendFeatureScoped
internal abstract class LandingComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<LandingViewModel.Factory>() {

    companion object
}

internal expect fun LandingComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): LandingComponent

@Composable
internal fun rememberLandingComponent(
    navController: NavHostController,
): LandingComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        LandingComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}