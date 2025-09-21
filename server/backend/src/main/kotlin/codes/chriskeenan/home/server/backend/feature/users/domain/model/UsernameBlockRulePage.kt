package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.pagination.Page
import codes.chriskeenan.home.shared.contract.pagination.PageInfo

public data class UsernameBlockRulePage public constructor(
    public val rules: List<UsernameBlockRule> = emptyList(),
    public val info: PageInfo = PageInfo(),
) : Page<UsernameBlockRule> {

    override suspend fun get(): List<UsernameBlockRule> = rules
}