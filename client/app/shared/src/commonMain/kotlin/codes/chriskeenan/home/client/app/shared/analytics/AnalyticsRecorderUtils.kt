package codes.chriskeenan.home.client.app.shared.analytics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.shared.port.telemetry.analytics.AnalyticsRecorder

@Composable
public fun rememberAnalyticsRecorder(): AnalyticsRecorder {
    val applicationComponent = LocalApplicationComponent.current

    return remember(applicationComponent) {
        applicationComponent.analyticsRecorder
    }
}