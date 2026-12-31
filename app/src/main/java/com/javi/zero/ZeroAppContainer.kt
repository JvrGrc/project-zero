package com.javi.zero

import android.content.Context
import com.javi.zero.core.modules.ModuleController
import com.javi.zero.core.modules.ModuleLifecycleManager
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.storage.ZeroDataStore
import com.javi.zero.modules.ModuleRegistry
import com.javi.zero.modules.dashboard.DashboardModule
import com.javi.zero.modules.toolbox.ToolboxModule

class ZeroAppContainer(context: Context) {
    private val moduleRegistry = ModuleRegistry(
        modules = listOf(DashboardModule(), ToolboxModule())
    )
    private val moduleManager = ModuleManager(moduleRegistry.getAvailableModules())

    private val lifecycleManager = ModuleLifecycleManager()

    private val dataStore = ZeroDataStore(context)

    val moduleController = ModuleController(
        moduleManager = moduleManager,
        dataStore = dataStore,
        lifecycleManager = lifecycleManager
    )
}