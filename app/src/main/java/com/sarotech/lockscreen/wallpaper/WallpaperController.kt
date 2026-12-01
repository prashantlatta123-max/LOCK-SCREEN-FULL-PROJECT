package com.sarotech.lockscreen.wallpaper

import android.app.WallpaperManager
import android.content.Context
import android.graphics.Bitmap
import android.os.Build

class WallpaperController(private val context: Context) {
    fun applyLockScreen(bitmap: Bitmap) {
        val manager = WallpaperManager.getInstance(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            manager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
        } else {
            @Suppress("DEPRECATION")
            manager.setBitmap(bitmap)
        }
    }
}
