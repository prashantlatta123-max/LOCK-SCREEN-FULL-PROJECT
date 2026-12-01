package com.sarotech.lockscreen.theme

import androidx.annotation.ColorInt
import android.graphics.Color

enum class ThemeId(val title: String, val subtitle: String) {
    LIQUID_GLASS("Liquid Glass", "Glossy translucent layers"),
    FROSTED_GLASS("Frosted Glass", "Soft blur and muted contrast"),
    CRYSTAL_GLASS("Crystal Glass", "Clear glass and bright edges"),
    OBSIDIAN_GLASS("Obsidian Glass", "Deep black glass"),
    AURORA_GLASS("Aurora Glass", "Color-shifting gradients"),
    SOFT_GLASS("Soft Glass", "Pastel translucent surfaces"),
    TITANIUM("Titanium", "Cool metallic surfaces"),
    BURGUNDY_GLASS("Burgundy Glass", "Deep burgundy premium finish")
}

enum class AnimationMode { ADAPTIVE, FULL, MINIMAL }

data class ThemePalette(
    @ColorInt val backgroundStart: Int,
    @ColorInt val backgroundEnd: Int,
    @ColorInt val surface: Int,
    @ColorInt val accent: Int,
    @ColorInt val textPrimary: Int,
    @ColorInt val textSecondary: Int,
    @ColorInt val border: Int,
    val blurRadius: Float = 0f,
    val reflectionStrength: Float = 0.35f
)

data class ThemeConfig(
    val id: ThemeId,
    val palette: ThemePalette,
    val animationMode: AnimationMode = AnimationMode.ADAPTIVE,
    val glassIntensity: Int = 70,
    val transparency: Int = 72,
    val reflection: Int = 45,
    val customHexAccent: String? = null
)

object ThemePresets {
    fun palette(id: ThemeId): ThemePalette = when (id) {
        ThemeId.LIQUID_GLASS -> ThemePalette(c("#101A32"), c("#315A82"), c("#BFFFFFFF"), c("#8EDCFF"), c("#FFFFFF"), c("#D6E7F5"), c("#99FFFFFF"), 16f, .8f)
        ThemeId.FROSTED_GLASS -> ThemePalette(c("#18212C"), c("#53677B"), c("#D9FFFFFF"), c("#A9D8F5"), c("#FFFFFF"), c("#DCE6EF"), c("#80FFFFFF"), 22f, .25f)
        ThemeId.CRYSTAL_GLASS -> ThemePalette(c("#14202B"), c("#426078"), c("#AFFFFFFF"), c("#D5F5FF"), c("#FFFFFF"), c("#D8EDF5"), c("#E6FFFFFF"), 8f, .9f)
        ThemeId.OBSIDIAN_GLASS -> ThemePalette(c("#050507"), c("#24242B"), c("#CC17171D"), c("#C5A6FF"), c("#FFFFFF"), c("#B9B9C4"), c("#55FFFFFF"), 10f, .35f)
        ThemeId.AURORA_GLASS -> ThemePalette(c("#102B35"), c("#49366B"), c("#B82FE0C0"), c("#70F0D2"), c("#FFFFFF"), c("#D6F5ED"), c("#88FFFFFF"), 18f, .75f)
        ThemeId.SOFT_GLASS -> ThemePalette(c("#596B82"), c("#B78CA8"), c("#DDF8F2FF"), c("#F6B7D2"), c("#252536"), c("#56566B"), c("#AFFFFFFF"), 20f, .2f)
        ThemeId.TITANIUM -> ThemePalette(c("#171B20"), c("#68717B"), c("#CCBFC7D0"), c("#D7E0EA"), c("#FFFFFF"), c("#D5DCE4"), c("#BFFFFFFF"), 6f, .65f)
        ThemeId.BURGUNDY_GLASS -> ThemePalette(c("#160B12"), c("#64283F"), c("#C83B1828"), c("#E6A6B8"), c("#FFFFFF"), c("#E8CBD4"), c("#88E6A6B8"), 14f, .6f)
    }
    private fun c(hex: String): Int = Color.parseColor(hex)
}
