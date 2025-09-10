package codes.chriskeenan.home.client.app.shared.util

import android.util.Log
import codes.chriskeenan.home.shared.port.telemetry.Logger
import codes.chriskeenan.home.shared.port.telemetry.Severity

internal actual val PlatformLogger: Logger = AndroidLogger

internal object AndroidLogger : Logger {

    override fun log(severity: Severity, tag: String?, message: String?, cause: Throwable?) {
        when (severity) {
            Severity.Debug -> Log.d(tag, message, cause)
            Severity.Info -> Log.i(tag, message, cause)
            Severity.Verbose -> Log.v(tag, message, cause)
            Severity.Warning -> Log.w(tag, message, cause)
            Severity.Error -> Log.e(tag, message, cause)
            Severity.Fatal -> Log.wtf(tag, message, cause)
        }
    }
}