package com.sarotech.lockscreen.theme

import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.view.View
import android.widget.TextView

object ThemeRenderer {
    fun applyBackground(view: View, config: ThemeConfig, radiusDp: Float = 28f) {
        val p = config.palette
        val d = view.resources.displayMetrics.density
        val radius = radiusDp * d
        val a = (config.transparency / 100f * 255).toInt().coerceIn(0,255)
        val surface = (p.surface and 0x00FFFFFF) or (a shl 24)
        val base = GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(p.backgroundStart,p.backgroundEnd)).apply { cornerRadius=radius }
        val glass = GradientDrawable().apply { setColor(surface); setStroke(d.toInt().coerceAtLeast(1),p.border); cornerRadius=radius }
        val shineA = (config.reflection / 100f * 65).toInt().coerceIn(0,100)
        val shine = GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
            intArrayOf((shineA shl 24) or 0x00FFFFFF,0x00FFFFFF,0x00000000)).apply { cornerRadius=radius }
        view.background = LayerDrawable(arrayOf(base,glass,shine))
    }
    fun applyText(v: TextView, c: ThemeConfig, secondary: Boolean=false) {
        v.setTextColor(if (secondary) c.palette.textSecondary else c.palette.textPrimary)
    }
}
