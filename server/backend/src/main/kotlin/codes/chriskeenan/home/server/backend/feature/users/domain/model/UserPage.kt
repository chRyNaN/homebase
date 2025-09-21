package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.pagination.Page
import codes.chriskeenan.home.shared.contract.pagination.PageInfo

public data class UserPage public constructor(
    public val users: List<User> = emptyList(),
    public val info: PageInfo = PageInfo(),
) : Page<User> {

    override suspend fun get(): List<User> = users
}