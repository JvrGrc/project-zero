package com.javi.zero

import android.content.Context
import com.javi.zero.core.modules.ModuleController
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.storage.ZeroDataStore
import com.javi.zero.modules.ModuleRegistry

class ZeroAppContainer(context: Context) {
    val moduleController = ModuleController(
        ModuleManager(ModuleRegistry.getAvailableModules()),
        ZeroDataStore(context)
    )
}