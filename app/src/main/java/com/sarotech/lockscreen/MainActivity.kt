section(root,"NOTIFICATIONS")
root.addView(text("Notification preview requires explicit Notification Access. Android keeps the actual lock-screen notification layout under system control.",12f,false))
root.addView(action("Open Notification Access settings") {
    startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
})