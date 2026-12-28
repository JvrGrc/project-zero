package com.javi.zero.core.modules

import androidx.compose.runtime.mutableStateListOf

class ModuleManager {
    private val modules = mutableStateListOf(
        ZeroModule(
            id = "dashboard",
            name = "Dashboard",
            description = "Panel principal de ZERO.",
            isEnabled = true
        ),
        ZeroModule(
            id = "toolbox",
            name = "Toolbox",
            description = "Herramientas para desarrolladores.",
            isEnabled = false
        )
    )

    fun getAllModules(): List<ZeroModule> { return modules }

    fun getEnabledModules(): List<ZeroModule> { return modules.filter { it.isEnabled } }

    fun setModuleEnabled(id: String, enabled: Boolean) {
        val index = modules.indexOfFirst { it.id == id }

        if (index != -1) {
            modules[index] = modules[index].copy(isEnabled = enabled)
        }
    }
}