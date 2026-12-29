package com.javi.zero.core.modules

import androidx.compose.runtime.mutableStateListOf

class ModuleManager(availableModules: List<ZeroModule>) {
    private val modules = mutableStateListOf<ModuleState>().apply {
        addAll(availableModules.map { module ->
            ModuleState(module = module, isEnabled = module.isCore)
        })
    }

    fun getAllModules(): List<ModuleState> { return modules }

    fun getEnabledModules(): List<ModuleState> { return modules.filter { it.isEnabled } }

    fun setModuleEnabled(id: String, enabled: Boolean) {
        val index = modules.indexOfFirst { it.module.id == id }

        if (index != -1) {
            val module = modules[index]

            if (module.module.isCore && !enabled) return

            modules[index] = module.copy(isEnabled = enabled)
        }
    }

    fun updateEnabledModules(enabledIds: Set<String>) {
        modules.forEach { module ->
            setModuleEnabled(
                id = module.module.id,
                enabled = module.module.isCore || module.module.id in enabledIds
            )
        }
    }
}