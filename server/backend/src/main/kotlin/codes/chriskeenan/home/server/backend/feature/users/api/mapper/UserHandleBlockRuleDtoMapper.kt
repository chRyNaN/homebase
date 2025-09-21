package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.api.model.MatchTypeDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.UsernameBlockRuleDto
import codes.chriskeenan.home.server.backend.feature.users.domain.model.MatchType
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsernameBlockRule
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UsernameBlockRuleDto.toUserHandleBlockRule(): UsernameBlockRule =
    UsernameBlockRule(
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