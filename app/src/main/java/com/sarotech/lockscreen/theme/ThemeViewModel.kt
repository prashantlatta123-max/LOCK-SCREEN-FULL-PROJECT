package com.sarotech.lockscreen.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ThemeViewModel(private val repository: ThemeRepository) : ViewModel() {
    val config = repository.config.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000),
        ThemeConfig(ThemeId.LIQUID_GLASS, ThemePresets.palette(ThemeId.LIQUID_GLASS)))

    fun selectTheme(id: ThemeId) {
        viewModelScope.launch { repository.update(config.value.copy(id=id, palette=ThemePresets.palette(id), customHexAccent=null)) }
    }
    fun setAnimationMode(mode: AnimationMode) = update { copy(animationMode=mode) }
    fun setGlassIntensity(v: Int) = update { copy(glassIntensity=v.coerceIn(0,100)) }
    fun setTransparency(v: Int) = update { copy(transparency=v.coerceIn(0,100)) }
    fun setReflection(v: Int) = update { copy(reflection=v.coerceIn(0,100)) }
    fun setCustomAccent(hex: String): Boolean {
        val parsed = runCatching { android.graphics.Color.parseColor(hex) }.getOrNull() ?: return false
        val current = config.value
        viewModelScope.launch { repository.update(current.copy(palette=current.palette.copy(accent=parsed), customHexAccent=hex)) }
        return true
    }
    private fun update(block: ThemeConfig.() -> ThemeConfig) {
        viewModelScope.launch { repository.update(config.value.block()) }
    }
}
