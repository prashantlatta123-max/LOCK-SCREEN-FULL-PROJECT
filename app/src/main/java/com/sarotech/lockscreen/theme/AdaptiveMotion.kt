package com.sarotech.lockscreen.theme

import android.animation.ObjectAnimator
import android.os.PowerManager
import android.view.View
import android.view.animation.DecelerateInterpolator

object AdaptiveMotion {
    fun animate(view: View, mode: AnimationMode, power: PowerManager?) {
        val duration = when {
            mode == AnimationMode.MINIMAL || power?.isPowerSaveMode == true -> 0L
            mode == AnimationMode.ADAPTIVE -> 180L
            else -> 320L
        }
        if (duration == 0L) { view.alpha = 1f; return }
        ObjectAnimator.ofFloat(view, View.ALPHA, .82f, 1f).apply {
            this.duration = duration
            interpolator = DecelerateInterpolator()
            start()
        }
    }
}
