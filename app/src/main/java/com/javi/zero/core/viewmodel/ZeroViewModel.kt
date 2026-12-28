package com.javi.zero.core.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.modules.ZeroModule

class ZeroViewModel : ViewModel() {
    private val moduleManager = ModuleManager()

    var modules by mutableStateOf(moduleManager.getAllModules())
        private set

    var currentScreen by mutableStateOf("dashboard")
        private set

    fun navigateTo(screen: String) {
        currentScreen = screen
    }

    fun toggleModule(id: String, enabled: Boolean) {
        moduleManager.setModuleEnabled(id, enabled)

        modules = moduleManager.getAllModules()
    }

    fun getEnabledModules(): List<ZeroModule> {
        return modules.filter { it.isEnabled }
    }
}