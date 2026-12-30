package com.javi.zero.core.modules

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ModuleLifecycleManager {
    private val activeModules = mutableSetOf<String>()
    private val mutex = Mutex()

    suspend fun enableModule(module: ZeroModule): Boolean {
        return mutex.withLock {
            if (module.id in activeModules) return@withLock true

            try {
                module.onEnable()
                activeModules.add(module.id)
                true
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                false
            }
        }
    }

    suspend fun disableModule(module: ZeroModule): Boolean {
        return mutex.withLock {
            if (module.id !in activeModules) return@withLock true

            try {
                module.onDisable()
                activeModules.remove(module.id)
                true
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                false
            }
        }
    }

    suspend fun isModuleActive(moduleId: String): Boolean {
        return mutex.withLock { moduleId in activeModules }
    }
}