package codes.chriskeenan.home.client.app.shared.notification

import android.app.PendingIntent

public actual class NotificationAction public constructor(
    public actual val title: String,
    public val iconRes: Int? = null,
    public val intent: PendingIntent
)