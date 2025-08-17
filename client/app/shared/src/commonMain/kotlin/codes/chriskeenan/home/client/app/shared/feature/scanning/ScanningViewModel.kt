package codes.chriskeenan.home.client.app.shared.feature.scanning

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class ScanningViewModel internal constructor() : ViewModel<ScanningStateModel>(
    initialStateValue = ScanningStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): ScanningViewModel = ScanningViewModel()
    }
}