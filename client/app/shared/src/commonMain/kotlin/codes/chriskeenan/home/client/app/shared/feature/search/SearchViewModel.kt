package codes.chriskeenan.home.client.app.shared.feature.search

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class SearchViewModel internal constructor() : ViewModel<SearchStateModel>(
    initialStateValue = SearchStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): SearchViewModel = SearchViewModel()
    }
}