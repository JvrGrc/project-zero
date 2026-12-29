package com.javi.zero.core.modules

import androidx.compose.runtime.mutableStateListOf

class ModuleManager {
    private val modules = mutableStateListOf<ZeroModule>().apply {
        addAll(ModuleRegistry.getAvailableModules())
    }

    fun getAllModules(): List<ZeroModule> { return modules }

    fun getEnabledModules(): List<ZeroModule> { return modules.filter { it.isEnabled } }

    fun setModuleEnabled(id: String, enabled: Boolean) {
        val index = modules.indexOfFirst { it.id == id }

        if (index != -1) {
            val module = modules[index]

            if (module.isCore && !enabled) return

            modules[index] = module.copy(isEnabled = enabled)
        }
    }

    fun updateEnabledModules(enabledIds: Set<String>) {
        modules.forEach { module ->
            setModuleEnabled(
                module.id,
                module.isCore || module.id in enabledIds
            )
        }
    }
}