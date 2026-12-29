package com.javi.zero.core.modules

import com.javi.zero.core.storage.ZeroDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ModuleController (
    private val moduleManager: ModuleManager,
    private val dataStore: ZeroDataStore
) {
    val modules: Flow<List<ModuleState>> = dataStore.enabledModules.map { enabledIds ->
        moduleManager.updateEnabledModules(enabledIds)
        moduleManager.getAllModules()
    }

    suspend fun setModuleEnabled(id: String, enabled: Boolean) {
        moduleManager.setModuleEnabled(id, enabled)
        dataStore.setModuleEnabled(id, enabled)
    }
}