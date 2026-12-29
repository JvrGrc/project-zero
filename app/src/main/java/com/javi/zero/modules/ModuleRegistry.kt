package com.javi.zero.modules

import com.javi.zero.core.modules.ZeroModule
import com.javi.zero.modules.dashboard.DashboardModule
import com.javi.zero.modules.toolbox.ToolboxModule

object ModuleRegistry {
    fun getAvailableModules(): List<ZeroModule> {
        return listOf(
            DashboardModule(),
            ToolboxModule()
        )
    }
}