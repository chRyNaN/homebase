package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureScoped
import codes.chriskeenan.home.server.frontend.di.LocalFrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.feature.auth.ui.signup.SignUpViewModel
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FrontendFeatureScoped
internal abstract class ConsentComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<ConsentViewModel.Factory>() {

    companion object
}

internal expect fun ConsentComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): ConsentComponent

@Composable
internal fun rememberConsentComponent(
    navController: NavHostController,
): ConsentComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        ConsentComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}