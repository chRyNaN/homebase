package codes.chriskeenan.home.client.app.android.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.android.di.create
import codes.chriskeenan.home.client.app.shared.App
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.util.InAppPreferredUriHandler

internal class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val coroutineScope = rememberCoroutineScope()
            val uriHandler = InAppPreferredUriHandler
            val applicationComponent = this.applicationComponent
            val presentationComponent = remember(applicationComponent) {
                PresentationComponent.create(
                    activity = this,
                    presentationCoroutineScope = coroutineScope,
                    uriHandler = uriHandler,
                    permissionRequester = this
                )
            }

            App(
                modifier = Modifier.fillMaxSize(),
                applicationComponent = applicationComponent,
                presentationComponent = presentationComponent,
            )
        }
    }

    companion object {

        fun newIntent(context: Context) =
            Intent(context, MainActivity::class.java)
    }
}