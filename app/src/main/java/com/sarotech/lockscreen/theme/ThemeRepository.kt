package com.sarotech.lockscreen.theme

import kotlinx.coroutines.flow.Flow

class ThemeRepository(private val store: ThemeDataStore) {
    val config: Flow<ThemeConfig> = store.config
    suspend fun update(config: ThemeConfig) = store.save(config)
}
