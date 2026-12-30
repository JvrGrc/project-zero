package com.javi.zero.modules.dashboard

import androidx.compose.runtime.Composable
import com.javi.zero.core.modules.ModuleState
import com.javi.zero.core.navigation.ModuleScreenProvider

class DashboardModule : ModuleScreenProvider {
    override val id = "dashboard"
    override val name = "Dashboard"
    override val description = "Panel Principal de ZERO."
    override val isCore = true

    @Composable
    override fun Content(modules: List<ModuleState>) {
        DashboardScreen(modules = modules.filter { it.isEnabled && it.isActive })
    }
}