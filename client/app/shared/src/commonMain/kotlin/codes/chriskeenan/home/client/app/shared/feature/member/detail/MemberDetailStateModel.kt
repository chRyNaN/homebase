package codes.chriskeenan.home.client.app.shared.feature.member.detail

import androidx.compose.runtime.Immutable

@Immutable
internal data class MemberDetailStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)