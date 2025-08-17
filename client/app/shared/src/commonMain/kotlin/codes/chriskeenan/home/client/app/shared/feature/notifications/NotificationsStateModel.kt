package codes.chriskeenan.home.client.app.shared.feature.notifications

import androidx.compose.runtime.Immutable

@Immutable
internal data class NotificationsStateModel(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)