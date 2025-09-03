package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model.RegisteredValue
import codes.chriskeenan.home.server.frontend.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class ConsentViewModel internal constructor(

) : ViewModel<ConsentStateModel>(initialStateValue = ConsentStateModel()) {

    fun load() {

    }

    fun toggleScope(checked: Boolean, scope: RegisteredValue<String>) {

    }

    fun toggleResource(checked: Boolean, resource: RegisteredValue<String>) {

    }

    fun cancel() {

    }

    fun authorize() {

    }

    class Factory @Inject constructor() {
        fun create(): ConsentViewModel = ConsentViewModel()
    }
}