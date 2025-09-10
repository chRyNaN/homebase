package codes.chriskeenan.home.client.app.shared.util

import codes.chriskeenan.home.shared.port.telemetry.Logger

internal expect val PlatformLogger: Logger

public val Logger.Companion.Platform: Logger get() = PlatformLogger