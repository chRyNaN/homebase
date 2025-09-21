package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsernameBlockRule
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsernameBlockRulePage
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

public interface UsernameBlockRuleRepository {

    public suspend fun count(): Long

    public suspend fun get(id: String): UsernameBlockRule?

    public suspend fun getPage(
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UsernameBlockRulePage

    @OptIn(ExperimentalTime::class)
    public suspend fun matches(
        username: String,
        at: Instant = Clock.System.now(),
        limit: UInt = 100u,
    ): List<UsernameBlockRule>

    public suspend fun create(rule: UsernameBlockRule): UsernameBlockRule

    public suspend fun update(rule: UsernameBlockRule): UsernameBlockRule?

    public suspend fun delete(id: String): Boolean

    public companion object
}