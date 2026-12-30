package com.javi.zero.core.modules

import com.javi.zero.core.storage.ZeroDataStore
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class ModuleController (
    private val moduleManager: ModuleManager,
    private val dataStore: ZeroDataStore,
    private val lifecycleManager: ModuleLifecycleManager
) {
    private val mutex = Mutex()
    val modules: StateFlow<List<ModuleState>> = moduleManager.modules

    suspend fun setModuleEnabled(id: String, enabled: Boolean) {
        mutex.withLock {
            val module = moduleManager.getAllModules().firstOrNull { it.module.id == id }
                ?: return@withLock

            if (module.isEnabled == enabled) return@withLock
            if (module.module.isCore && !enabled) return@withLock

            val wasActive = lifecycleManager.isModuleActive(id)
            val success = if (enabled) {
                lifecycleManager.enableModule(module.module)
            } else {
                lifecycleManager.disableModule(module.module)
            }

            if (!success) return@withLock

            moduleManager.setModuleEnabled(id, enabled)
            moduleManager.setModuleActive(id = id, active = enabled)

            try {
                dataStore.setModuleEnabled(id, enabled)
            } catch (e: Exception) {
                withContext(NonCancellable) {
                    if (wasActive) {
                        lifecycleManager.enableModule(module.module)
                    } else {
                        lifecycleManager.disableModule(module.module)
                    }

                    moduleManager.setModuleEnabled(id, module.isEnabled)
                    moduleManager.setModuleActive(
                        id = id,
                        active = lifecycleManager.isModuleActive(id)
                    )
                }

                throw e
            }
        }
    }

    suspend fun restoreModules(enabledIds: Set<String>) {
        mutex.withLock {
            moduleManager.updateEnabledModules(enabledIds)

            moduleManager.getEnabledModules().forEach { module ->
                val isActive = lifecycleManager.enableModule(module.module)
                moduleManager.setModuleActive(id = module.module.id, active = isActive)
            }
        }
    }

    suspend fun initialize() {
        val enabledIds = dataStore.enabledModules.first()
        restoreModules(enabledIds)
    }
}