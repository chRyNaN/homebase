package codes.chriskeenan.home.client.app.shared.feature.settings

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class SettingsViewModel internal constructor() : ViewModel<SettingsStateModel>(
    initialStateValue = SettingsStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): SettingsViewModel = SettingsViewModel()
    }
}