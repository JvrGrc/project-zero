package com.javi.zero.modules

import com.javi.zero.core.modules.ZeroModule
import com.javi.zero.core.navigation.ModuleScreenProvider
import com.javi.zero.modules.dashboard.DashboardModule
import com.javi.zero.modules.toolbox.ToolboxModule

object ModuleRegistry {
    private val modules: List<ZeroModule> = listOf(DashboardModule(), ToolboxModule())

    fun getAvailableModules(): List<ZeroModule> { return modules }

    fun getScreenProviders(): List<ModuleScreenProvider> {
        return getAvailableModules().filterIsInstance<ModuleScreenProvider>()
    }
}