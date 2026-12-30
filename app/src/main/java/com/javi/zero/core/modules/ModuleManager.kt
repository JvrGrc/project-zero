package com.javi.zero.core.modules

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ModuleManager(availableModules: List<ZeroModule>) {
    private val _modules = MutableStateFlow(
        availableModules.map { module ->
            ModuleState(module = module, isEnabled = module.isCore)
        }
    )

    val modules: StateFlow<List<ModuleState>> = _modules.asStateFlow()

    fun getAllModules(): List<ModuleState> { return _modules.value }

    fun getEnabledModules(): List<ModuleState> { return _modules.value.filter { it.isEnabled } }

    fun setModuleEnabled(id: String, enabled: Boolean) {
        _modules.value = _modules.value.map { module ->
            if (module.module.id == id) {
                if (module.module.isCore && !enabled) { module }
                else { module.copy(isEnabled = enabled) }
            }
            else { module }
        }
    }

    fun updateEnabledModules(enabledIds: Set<String>) {
        _modules.value = _modules.value.map { module ->
            module.copy(
                isEnabled = module.module.isCore || module.module.id in enabledIds,
                isActive = false
            )
        }
    }

    fun setModuleActive(id: String, active: Boolean) {
        _modules.value = _modules.value.map { module ->
            if (module.module.id == id) {
                module.copy(isActive = active && module.isEnabled)
            }
            else { module }
        }
    }
}