package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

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
internal abstract class VerifyComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<VerifyViewModel.Factory>() {

    companion object
}

internal expect fun VerifyComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): VerifyComponent

@Composable
internal fun rememberVerifyComponent(
    navController: NavHostController,
): VerifyComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        VerifyComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}