package codes.chriskeenan.home.client.app.shared.feature.member.list

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class MemberListViewModel internal constructor() : ViewModel<MemberListStateModel>(
    initialStateValue = MemberListStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): MemberListViewModel = MemberListViewModel()
    }
}