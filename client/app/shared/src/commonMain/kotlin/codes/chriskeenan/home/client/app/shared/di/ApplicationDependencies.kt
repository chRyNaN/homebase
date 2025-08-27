package codes.chriskeenan.home.client.app.shared.di

import codes.chriskeenan.home.client.app.shared.analytics.AnalyticsRecorder
import codes.chriskeenan.home.client.app.shared.util.ApplicationCoroutineScope
import codes.chriskeenan.home.client.app.shared.util.HomeImageLoaderFactory
import codes.chriskeenan.home.client.app.shared.core.data.network.KtorfitFactory
import codes.chriskeenan.home.client.app.shared.util.Logger
import codes.chriskeenan.home.client.app.shared.util.ThemeSettings
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

public expect interface ApplicationDependencies {

    public val serializersModule: SerializersModule
    public val json: Json
    public val httpClient: HttpClient
    public val ktorfitFactory: KtorfitFactory

    @OptIn(ExperimentalTime::class)
    public val clock: Clock
    public val logger: Logger
    public val analyticsRecorder: AnalyticsRecorder
    public val applicationCoroutineScope: ApplicationCoroutineScope
    public val imageLoaderFactory: HomeImageLoaderFactory

    public val keyValueStorage: MutableKeyValueStorage<String>
    public val themeSettings: ThemeSettings

    public companion object
}