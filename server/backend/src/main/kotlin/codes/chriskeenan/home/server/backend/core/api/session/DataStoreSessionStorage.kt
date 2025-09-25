package codes.chriskeenan.home.server.backend.core.api.session

import codes.chriskeenan.home.shared.port.storage.store.DataStore
import codes.chriskeenan.home.shared.port.storage.store.get
import codes.chriskeenan.home.shared.port.storage.store.set
import io.ktor.server.sessions.SessionStorage
import me.tatarka.inject.annotations.Inject

internal class DataStoreSessionStorage @Inject internal constructor(
    private val dataStore: DataStore
) : SessionStorage {

    override suspend fun read(id: String): String =
        dataStore.get(key = key(id))
            ?: throw NoSuchElementException("No session found for id '$id'.")

    override suspend fun write(id: String, value: String) {
        dataStore.set(
            key = key(id),
            value = value
        )
    }

    override suspend fun invalidate(id: String) {
        dataStore.remove(key = key(id))
    }

    private fun key(id: String) = "session:$id"
}