package codes.chriskeenan.home.client.app.shared.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf

@FeatureScoped
public abstract class FeatureComponent<ViewModelFactory> : FeatureDependencies<ViewModelFactory> {

    public companion object
}

/**
 * Provides access to the [FeatureComponent] from [Composable] functions.
 */
public val LocalFeatureComponent: ProvidableCompositionLocal<FeatureComponent<*>> =
    staticCompositionLocalOf { error("No FeatureComponent was provided.") }