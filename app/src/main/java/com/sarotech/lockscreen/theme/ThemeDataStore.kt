package com.sarotech.lockscreen.theme

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.themeStore by preferencesDataStore(name = "sarotech_theme")

class ThemeDataStore(private val context: Context) {
    private val themeKey = stringPreferencesKey("theme_id")
    private val modeKey = stringPreferencesKey("animation_mode")
    private val glassKey = intPreferencesKey("glass_intensity")
    private val transparencyKey = intPreferencesKey("transparency")
    private val reflectionKey = intPreferencesKey("reflection")
    private val accentKey = stringPreferencesKey("custom_accent")

    val config: Flow<ThemeConfig> = context.themeStore.data.map { p ->
        val id = runCatching { ThemeId.valueOf(p[themeKey] ?: ThemeId.LIQUID_GLASS.name) }.getOrDefault(ThemeId.LIQUID_GLASS)
        val mode = runCatching { AnimationMode.valueOf(p[modeKey] ?: AnimationMode.ADAPTIVE.name) }.getOrDefault(AnimationMode.ADAPTIVE)
        val base = ThemePresets.palette(id)
        val custom = p[accentKey]
        val palette = if (!custom.isNullOrBlank()) runCatching { base.copy(accent = android.graphics.Color.parseColor(custom)) }.getOrDefault(base) else base
        ThemeConfig(id, palette, mode, (p[glassKey] ?: 70).coerceIn(0,100),
            (p[transparencyKey] ?: 72).coerceIn(0,100), (p[reflectionKey] ?: 45).coerceIn(0,100), custom)
    }

    suspend fun save(config: ThemeConfig) {
        context.themeStore.edit { p ->
            p[themeKey] = config.id.name
            p[modeKey] = config.animationMode.name
            p[glassKey] = config.glassIntensity.coerceIn(0,100)
            p[transparencyKey] = config.transparency.coerceIn(0,100)
            p[reflectionKey] = config.reflection.coerceIn(0,100)
            config.customHexAccent?.let { p[accentKey] = it } ?: p.remove(accentKey)
        }
    }
}
