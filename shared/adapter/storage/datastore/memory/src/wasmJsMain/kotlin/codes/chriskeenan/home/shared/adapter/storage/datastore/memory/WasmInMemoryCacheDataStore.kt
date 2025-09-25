package codes.chriskeenan.home.shared.adapter.storage.datastore.memory

import codes.chriskeenan.home.shared.port.storage.store.DataStore
import kotlinx.serialization.StringFormat
import kotlin.time.Clock
import kotlin.time.Duration

public actual fun InMemoryCacheDataStore(
    format: StringFormat,
    maxSize: Int?,
    expirationAfterWrite: Duration?,
    clock: Clock,
): DataStore = TODO()