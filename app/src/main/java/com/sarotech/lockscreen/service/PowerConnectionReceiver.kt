package com.sarotech.lockscreen.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class PowerConnectionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Receives charging connect/disconnect events. UI presentation is handled
        // only while the app is visible; no persistent background overlay is started.
    }
}
