package codes.chriskeenan.home.client.app.shared.util

import android.content.Context
import android.os.Bundle
import android.provider.Browser
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.UriHandler
import androidx.core.net.toUri

public actual val InAppPreferredUriHandler: UriHandler
    @Composable
    get() {
        val context = LocalContext.current

        return remember(context) {
            AndroidCustomTabsUriHandler(context = context)
        }
    }

internal class AndroidCustomTabsUriHandler internal constructor(
    private val context: Context
) : UriHandler {

    /**
     * Opens the given URI in a custom tab.
     * By default, this does not use incognito mode.
     *
     * @param uri The URI to open
     */
    override fun openUri(uri: String) {
        launchCustomTab(
            context = context,
            url = uri,
            preferPrivate = false
        )
    }

    /**
     * Launches a URL in a Custom Tab with optional configuration.
     *
     * @param context The context to use for launching the Custom Tab
     * @param url The URL to load in the Custom Tab
     * @param preferPrivate Whether to prefer opening in an incognito/private tab if available
     * @param customHeaders Optional HTTP headers to send with the request
     * @param customize Optional lambda to further customize the CustomTabsIntent.Builder
     */
    private fun launchCustomTab(
        context: Context,
        url: String,
        preferPrivate: Boolean = true,
        customHeaders: Map<String, String>? = null,
        customize: CustomTabsIntent.Builder.() -> Unit = { }
    ) {
        val builder = CustomTabsIntent.Builder()
            .setShowTitle(false)
            .setUrlBarHidingEnabled(true)
            .setBookmarksButtonEnabled(false)
            .setDownloadButtonEnabled(false)
            .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
            .setSendToExternalDefaultHandlerEnabled(true)

        builder.customize()

        builder.build()
            .apply {
                intent.putExtra(Browser.EXTRA_CREATE_NEW_TAB, true)
                intent.putExtra(Browser.EXTRA_APPLICATION_ID, context.packageName)

                // Add headers if provided
                if (customHeaders != null) {
                    val bundle = Bundle()

                    customHeaders.entries.forEach { entry ->
                        bundle.putString(entry.key, entry.value)
                    }

                    intent.putExtra(Browser.EXTRA_HEADERS, bundle)
                }

                // Set incognito mode if preferred
                if (preferPrivate) {
                    // Tries to force incognito mode:
                    // https://stackoverflow.com/a/72540492
                    intent.putExtra("com.google.android.apps.chrome.EXTRA_OPEN_NEW_INCOGNITO_TAB", true)

                    // Undocumented - mentioned by AI
                    intent.putExtra("com.android.chrome.PRIVATE_MODE", true)

                    // Firefox:
                    // https://bugzilla.mozilla.org/show_bug.cgi?id=1347583
                    // https://hg-edge.mozilla.org/integration/autoland/rev/4b90d988f654
                    intent.putExtra("private_tab", true)
                }
            }
            .launchUrl(context, url.toUri())
    }
}