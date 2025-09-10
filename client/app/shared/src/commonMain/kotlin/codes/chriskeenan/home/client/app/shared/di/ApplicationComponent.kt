package codes.chriskeenan.home.client.app.shared.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import codes.chriskeenan.home.shared.port.telemetry.analytics.AnalyticsRecorder
import codes.chriskeenan.home.shared.port.telemetry.analytics.LoggerAnalyticsRecorder
import codes.chriskeenan.home.client.app.shared.util.HomeImageLoaderFactory
import codes.chriskeenan.home.client.app.shared.util.Logger
import coil3.SingletonImageLoader
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Provides
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@ApplicationScoped
public abstract class ApplicationComponent public constructor() : ApplicationDependencies {

    @OptIn(ExperimentalTime::class)
    @Provides
    @ApplicationScoped
    public fun provideClock(): Clock = Clock.System

    @Provides
    @ApplicationScoped
    public fun provideLogger(): Logger = Logger

    @Provides
    @ApplicationScoped
    public fun provideAnalyticsRecorder(
        logger: Logger,
        json: Json,
    ): AnalyticsRecorder = LoggerAnalyticsRecorder(
        logger = logger,
        json = json
    )

    @Provides
    @ApplicationScoped
    public fun provideImageLoaderFactory(
        factory: HomeImageLoaderFactory
    ): SingletonImageLoader.Factory = factory

    public companion object
}

/**
 * Provides access to the [ApplicationComponent] from [Composable] functions.
 */
public val LocalApplicationComponent: ProvidableCompositionLocal<ApplicationComponent> =
    staticCompositionLocalOf { error("No ApplicationComponent was provided.") }