package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.pagination.Page
import codes.chriskeenan.home.shared.contract.pagination.PageInfo

public data class UserAccessRequestPage public constructor(
    public val requests: List<UserAccessRequest> = emptyList(),
    public val info: PageInfo = PageInfo(),
) : Page<UserAccessRequest> {

    override suspend fun get(): List<UserAccessRequest> = requests
}