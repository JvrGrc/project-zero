package com.javi.zero.core.modules

object ModuleRegistry {
    fun getAvailableModules(): List<ZeroModule> {
        return listOf(
            ZeroModule(
                id = "dashboard",
                name = "Dashboard",
                description = "Panel principal de ZERO.",
                isEnabled = true,
                isCore = true
            ),
            ZeroModule(
                id = "toolbox",
                name = "Toolbox",
                description = "Herramientas para desarrolladores.",
                category = "development"
            )
        )
    }
}