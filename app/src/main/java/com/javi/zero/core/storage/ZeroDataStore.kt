package com.javi.zero.core.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "zero_preferences"
)

class ZeroDataStore( private val context: Context ) {
    companion object {
        private val ENABLED_MODULES =
            stringSetPreferencesKey("enabled_modules")
    }

    val enabledModules: Flow<Set<String>> =
        context.dataStore.data.map { preferences ->
            preferences[ENABLED_MODULES] ?: setOf("dashboard")
        }

    suspend fun setModuleEnabled(
        moduleId: String,
        enabled: Boolean
    ) {
        if (moduleId == "dashboard" && !enabled) return

        context.dataStore.edit { preferences ->

            val currentModules =
                preferences[ENABLED_MODULES] ?: setOf("dashboard")

            preferences[ENABLED_MODULES] =
                if (enabled) {
                    currentModules + moduleId
                } else {
                    currentModules - moduleId
                }
        }
    }
}