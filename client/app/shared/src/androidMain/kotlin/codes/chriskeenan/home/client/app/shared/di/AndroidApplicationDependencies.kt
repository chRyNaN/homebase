package codes.chriskeenan.home.client.app.shared.di

import codes.chriskeenan.home.client.app.shared.analytics.AnalyticsRecorder
import codes.chriskeenan.home.client.app.shared.util.ApplicationContext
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

public actual interface ApplicationDependencies {

    public actual val serializersModule: SerializersModule
    public actual val json: Json
    public actual val httpClient: HttpClient
    public actual val ktorfitFactory: KtorfitFactory

    @OptIn(ExperimentalTime::class)
    public actual val clock: Clock
    public actual val logger: Logger
    public actual val analyticsRecorder: AnalyticsRecorder
    public actual val applicationCoroutineScope: ApplicationCoroutineScope
    public actual val imageLoaderFactory: HomeImageLoaderFactory

    public actual val keyValueStorage: MutableKeyValueStorage<String>
    public actual val themeSettings: ThemeSettings

    public val applicationContext: ApplicationContext

    public actual companion object
}