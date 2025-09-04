package codes.chriskeenan.home.client.app.shared.core.data.store

import codes.chriskeenan.home.client.core.data.store.DataStore
import codes.chriskeenan.home.client.core.data.store.DataStoreProperty
import codes.chriskeenan.home.client.core.data.store.property
import me.tatarka.inject.annotations.Inject

public class AuthorizationTokenStore @Inject public constructor(
    dataStore: DataStore
) {

    public val authorizationToken: DataStoreProperty<String> by dataStore.property(
        key = "codes.chriskeenan.home.client.app.shared.core.data.store.AuthorizationToken"
    )
}