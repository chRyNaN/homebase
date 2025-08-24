package codes.chriskeenan.home.client.app.shared.feature.member.detail

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class MemberDetailViewModel internal constructor() : ViewModel<MemberDetailStateModel>(
    initialStateValue = MemberDetailStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): MemberDetailViewModel = MemberDetailViewModel()
    }
}