package com.javi.zero.core.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.javi.zero.core.modules.ModuleController
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.modules.ZeroModule
import com.javi.zero.core.storage.ZeroDataStore
import kotlinx.coroutines.launch

class ZeroViewModel(application: Application) : AndroidViewModel(application) {
    private val moduleController = ModuleController(
        ModuleManager(),
        ZeroDataStore(application)
    )

    var modules by mutableStateOf(emptyList<ZeroModule>())
        private set

    var currentScreen by mutableStateOf("dashboard")
        private set

    init {
        viewModelScope.launch {
            moduleController.modules.collect { updateModules -> modules = updateModules }
        }
    }

    fun navigateTo(screen: String) { currentScreen = screen }

    fun toggleModule(id: String, enabled: Boolean) {
        viewModelScope.launch { moduleController.setModuleEnabled(id, enabled) }
    }

    fun getEnabledModules(): List<ZeroModule> { return modules.filter { it.isEnabled } }
}