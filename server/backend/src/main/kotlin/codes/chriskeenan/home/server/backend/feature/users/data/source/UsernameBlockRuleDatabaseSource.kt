package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsernameBlockRule
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsernameBlockRulePage
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UsernameBlockRuleRepository
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import me.tatarka.inject.annotations.Inject
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

internal class UsernameBlockRuleDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UsernameBlockRuleRepository {

    override suspend fun count(): Long {
        TODO("Not yet implemented")
    }

    override suspend fun get(id: String): UsernameBlockRule? {
        TODO("Not yet implemented")
    }

    override suspend fun getPage(
        cursor: Cursor?,
        direction: Direction,
        count: UInt
    ): UsernameBlockRulePage {
        TODO("Not yet implemented")
    }

    @OptIn(ExperimentalTime::class)
    override suspend fun matches(
        username: String,
        at: Instant,
        limit: UInt
    ): List<UsernameBlockRule> {
        TODO("Not yet implemented")
    }

    override suspend fun create(rule: UsernameBlockRule): UsernameBlockRule {
        TODO("Not yet implemented")
    }

    override suspend fun update(rule: UsernameBlockRule): UsernameBlockRule? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}