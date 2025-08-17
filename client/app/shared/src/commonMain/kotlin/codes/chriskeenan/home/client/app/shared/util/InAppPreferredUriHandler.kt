package codes.chriskeenan.home.client.app.shared.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.UriHandler

/**
 * A UriHandler that attempts to open URLs using the best available platform-specific implementation,
 * with a preference for in-app experiences where supported:
 *
 * - Android: Uses CustomTabs for an in-app browser experience
 * - iOS: Uses Safari View Controller for an in-app browser experience
 * - JVM: Uses the system's default browser (not in-app)
 *
 * This handler optimizes for user experience by preferring in-app browsing when available,
 * but falls back to system browsers when necessary. The actual behavior may vary
 * depending on the platform capabilities and user settings.
 */
public expect val InAppPreferredUriHandler: UriHandler
    @Composable get