package codes.chriskeenan.home.client.app.shared.util

import codes.chriskeenan.home.shared.port.telemetry.Logger

internal actual val PlatformLogger: Logger = Logger { _, _, _, _ -> }