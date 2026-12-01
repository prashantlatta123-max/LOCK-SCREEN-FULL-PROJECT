package com.sarotech.lockscreen

import com.sarotech.lockscreen.theme.ThemeId
import com.sarotech.lockscreen.theme.ThemePresets
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemePresetsTest {
    @Test fun allThemesHavePalettes() {
        assertEquals(8, ThemeId.values().size)
        ThemeId.values().forEach { id -> ThemePresets.palette(id) }
    }
}
