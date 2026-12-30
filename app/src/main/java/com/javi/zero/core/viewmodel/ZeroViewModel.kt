package com.javi.zero.core.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.javi.zero.core.modules.ModuleController
import com.javi.zero.core.modules.ModuleState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ZeroViewModel(private val moduleController: ModuleController): ViewModel() {

    var modules by mutableStateOf(emptyList<ModuleState>())
        private set

    var isInitialized by mutableStateOf(false)
        private set

    var initializationError by mutableStateOf<String?>(null)
        private set
    var currentScreen by mutableStateOf("dashboard")
        private set

    init {
        viewModelScope.launch {
            try {
                moduleController.initialize()
                modules = moduleController.modules.value
                isInitialized = true
                moduleController.modules.collect { updateModules -> modules = updateModules }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                initializationError = e.message ?: "Error al inicializar ZERO."
            }
        }
    }

    fun navigateTo(screen: String) { currentScreen = screen }

    fun toggleModule(id: String, enabled: Boolean) {
        viewModelScope.launch { moduleController.setModuleEnabled(id, enabled) }
    }

    fun getEnabledModules(): List<ModuleState> { return modules.filter { it.isEnabled } }
}