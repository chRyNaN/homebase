package codes.chriskeenan.home.client.app.shared.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf

@PresentationScoped
public abstract class PresentationComponent : PresentationDependencies {

    public companion object
}

/**
 * Provides access to the [PresentationComponent] from [Composable] functions.
 */
public val LocalPresentationComponent: ProvidableCompositionLocal<PresentationComponent> =
    staticCompositionLocalOf { error("No PresentationComponent was provided.") }