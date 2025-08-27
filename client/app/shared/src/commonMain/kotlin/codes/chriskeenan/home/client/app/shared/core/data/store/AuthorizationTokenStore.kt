package codes.chriskeenan.home.client.app.shared.core.data.store

import me.tatarka.inject.annotations.Inject

public class AuthorizationTokenStore @Inject public constructor(
    dataStore: DataStore
) {

    public val authorizationToken: DataStoreProperty<String> by dataStore.property(
        key = "codes.chriskeenan.home.client.app.shared.core.data.store.AuthorizationToken"
    )
}