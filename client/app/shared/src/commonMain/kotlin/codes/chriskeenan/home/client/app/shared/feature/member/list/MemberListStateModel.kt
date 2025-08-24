package codes.chriskeenan.home.client.app.shared.feature.member.list

import androidx.compose.runtime.Immutable

@Immutable
internal data class MemberListStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)