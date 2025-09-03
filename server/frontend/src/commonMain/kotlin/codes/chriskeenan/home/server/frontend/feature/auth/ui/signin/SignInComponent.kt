package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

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
internal abstract class SignInComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<SignInViewModel.Factory>() {

    companion object
}

internal expect fun SignInComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): SignInComponent

@Composable
internal fun rememberSignInComponent(
    navController: NavHostController,
): SignInComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        SignInComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}