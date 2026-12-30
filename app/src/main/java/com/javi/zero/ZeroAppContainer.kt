package com.javi.zero

import android.content.Context
import com.javi.zero.core.modules.ModuleController
import com.javi.zero.core.modules.ModuleLifecycleManager
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.storage.ZeroDataStore
import com.javi.zero.modules.ModuleRegistry

class ZeroAppContainer(context: Context) {
    private val moduleManager = ModuleManager(ModuleRegistry.getAvailableModules())

    private val lifecycleManager = ModuleLifecycleManager()

    private val dataStore = ZeroDataStore(context)

    val moduleController = ModuleController(
        moduleManager = moduleManager,
        dataStore = dataStore,
        lifecycleManager = lifecycleManager
    )
}