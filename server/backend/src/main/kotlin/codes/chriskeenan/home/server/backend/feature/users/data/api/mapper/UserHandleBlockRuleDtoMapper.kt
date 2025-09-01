package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.MatchTypeDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserHandleBlockRuleDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.MatchType
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserHandleBlockRule
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UserHandleBlockRuleDto.toUserHandleBlockRule(): UserHandleBlockRule =
    UserHandleBlockRule(
        id = id,
        phrase = phrase,
        matchType = matchType.toMatchType(),
        isCaseSensitive = isCaseSensitive,
        isWholeWord = isWholeWord,
        isActive = isActive,
        createdBy = createdBy,
        updatedBy = updatedBy,
        createdAt = createdAt,
        updatedAt = updatedAt,
        startsAt = startsAt,
        expiresAt = expiresAt,
        note = note,
    )

public fun MatchTypeDto.toMatchType(): MatchType =
    when (this) {
        MatchTypeDto.EXACT -> MatchType.EXACT
        MatchTypeDto.CONTAINS -> MatchType.CONTAINS
    }