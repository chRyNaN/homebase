package codes.chriskeenan.home.server.frontend.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf

@FrontendFeatureScoped
public abstract class FrontendFeatureComponent<ViewModelFactory> : FrontendFeatureDependencies<ViewModelFactory> {

    public companion object
}

/**
 * Provides access to the [FrontendFeatureComponent] from [Composable] functions.
 */
public val LocalFrontendFeatureComponent: ProvidableCompositionLocal<FrontendFeatureComponent<*>> =
    staticCompositionLocalOf { error("No FrontendFeatureComponent was provided.") }