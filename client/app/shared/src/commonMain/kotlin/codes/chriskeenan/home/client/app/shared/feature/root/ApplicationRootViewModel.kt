package codes.chriskeenan.home.client.app.shared.feature.root

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class ApplicationRootViewModel internal constructor() : ViewModel<ApplicationRootStateModel>(
    initialStateValue = ApplicationRootStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): ApplicationRootViewModel = ApplicationRootViewModel()
    }
}