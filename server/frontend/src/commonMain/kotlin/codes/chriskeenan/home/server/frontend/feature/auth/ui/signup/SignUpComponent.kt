package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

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
internal abstract class SignUpComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<SignUpViewModel.Factory>() {

    companion object
}

internal expect fun SignUpComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): SignUpComponent

@Composable
internal fun rememberSignUpComponent(
    navController: NavHostController,
): SignUpComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        SignUpComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}