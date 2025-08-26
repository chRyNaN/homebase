package codes.chriskeenan.home.client.app.shared.feature.users.data.repository

import app.cash.paging.PagingData
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.User
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserDetails
import kotlinx.coroutines.flow.Flow

public interface UserRepository {

    public fun getHomeUsersSummary(): Flow<HomeUsersSummary>

    public fun getUsers(pageSize: Int = 20): Flow<PagingData<User>>

    public fun searchUsers(
        query: String,
        pageSize: Int = 20
    ): Flow<PagingData<User>>

    public fun getUser(id: String): Flow<User?>

    public fun getUserDetails(id: String): Flow<UserDetails?>
}