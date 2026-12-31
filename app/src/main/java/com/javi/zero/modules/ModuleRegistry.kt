package com.javi.zero.modules

import com.javi.zero.core.modules.ZeroModule
import com.javi.zero.core.navigation.ModuleScreenProvider

class ModuleRegistry(private val modules: List<ZeroModule>) {
    fun getAvailableModules(): List<ZeroModule> { return modules }
}