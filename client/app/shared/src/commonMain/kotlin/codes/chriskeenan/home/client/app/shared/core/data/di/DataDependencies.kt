package codes.chriskeenan.home.client.app.shared.core.data.di

import codes.chriskeenan.home.client.app.shared.core.data.store.DataStore
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule

@DataScoped
public interface DataDependencies {

    public val serializersModule: SerializersModule
    public val json: Json
    public val httpClient: HttpClient
    public val ktorfit: Ktorfit
    public val dataStore: DataStore
    public val keyValueStorage: MutableKeyValueStorage<String>
}