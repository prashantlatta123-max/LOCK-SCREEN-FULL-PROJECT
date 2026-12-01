package com.sarotech.lockscreen.service

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotificationCaptureService : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // Notification content is deliberately not persisted by default.
        // Add an explicit, user-controlled preview repository before displaying content.
    }
    override fun onNotificationRemoved(sbn: StatusBarNotification) {}
}
