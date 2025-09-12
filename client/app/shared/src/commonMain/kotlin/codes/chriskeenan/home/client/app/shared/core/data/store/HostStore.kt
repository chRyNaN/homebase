package codes.chriskeenan.home.client.app.shared.core.data.store

import codes.chriskeenan.home.shared.port.storage.store.DataStore
import codes.chriskeenan.home.shared.port.storage.store.DataStoreProperty
import codes.chriskeenan.home.shared.port.storage.store.property
import me.tatarka.inject.annotations.Inject

public class HostStore @Inject public constructor(
    dataStore: DataStore
) {

    public val host: DataStoreProperty<String> by dataStore.property(
        key = "codes.chriskeenan.home.client.app.shared.core.data.store.Host"
    )
}