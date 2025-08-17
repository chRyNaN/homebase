package codes.chriskeenan.home.client.app.shared.feature.list

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class ListViewModel internal constructor() : ViewModel<ListStateModel>(
    initialStateValue = ListStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): ListViewModel = ListViewModel()
    }
}