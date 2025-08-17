package codes.chriskeenan.home.client.app.android.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.core.net.toUri

internal class DeepLinkForwardingActivity : BaseActivity() {

    private val redirectUri by lazy {
        intent?.extras?.getString(EXTRA_REDIRECT_URI)?.toUri()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val uri = intent?.data ?: redirectUri

        // TODO: Handle deep links

        startActivity(MainActivity.newIntent(context = this))
    }

    companion object {

        private const val EXTRA_REDIRECT_URI = "redirectUri"

        fun newIntent(context: Context, redirectUri: String? = null) =
            Intent(context, DeepLinkForwardingActivity::class.java).apply {
                putExtra(EXTRA_REDIRECT_URI, redirectUri)
            }
    }
}