package com.javi.zero.core.navigation

import androidx.compose.runtime.Composable
import com.javi.zero.core.modules.ModuleState
import com.javi.zero.core.modules.ZeroModule

interface ModuleScreenProvider : ZeroModule {
    val navigationItem: ModuleNavigationItem?
    @Composable
    fun Content(modules: List<ModuleState>)
}