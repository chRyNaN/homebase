package codes.chriskeenan.home.client.app.shared.feature.notifications

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class NotificationsViewModel internal constructor() : ViewModel<NotificationsStateModel>(
    initialStateValue = NotificationsStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): NotificationsViewModel = NotificationsViewModel()
    }
}