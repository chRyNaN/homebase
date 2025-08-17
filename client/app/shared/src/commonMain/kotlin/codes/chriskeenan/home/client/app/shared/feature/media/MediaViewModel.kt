package codes.chriskeenan.home.client.app.shared.feature.media

import com.kodetools.statex.viewmodel.ViewModel
import me.tatarka.inject.annotations.Inject

internal class MediaViewModel internal constructor() : ViewModel<MediaStateModel>(
    initialStateValue = MediaStateModel()
) {

    class Factory @Inject constructor() {
        fun create(): MediaViewModel = MediaViewModel()
    }
}