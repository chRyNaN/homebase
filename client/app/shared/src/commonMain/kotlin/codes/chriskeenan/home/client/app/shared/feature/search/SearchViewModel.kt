package codes.chriskeenan.home.client.app.shared.feature.search

import com.kodetools.statex.viewmodel.ViewModel
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Inject

internal class SearchViewModel internal constructor() : ViewModel<SearchStateModel>(
    initialStateValue = SearchStateModel()
) {

    fun updateQuery(query: String) {
        viewModelScope.launch {
            // TODO:
        }
    }

    fun search() {
        viewModelScope.launch {
            // TODO:
        }
    }

    fun loadMore() {
        viewModelScope.launch {
            // TODO:
        }
    }

    fun clear() {
        viewModelScope.launch {
            // TODO:
        }
    }

    class Factory @Inject constructor() {
        fun create(): SearchViewModel = SearchViewModel()
    }
}