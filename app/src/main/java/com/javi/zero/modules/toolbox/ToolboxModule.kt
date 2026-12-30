package com.javi.zero.modules.toolbox

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.runtime.Composable
import com.javi.zero.core.modules.ModuleState
import com.javi.zero.core.navigation.ModuleNavigationItem
import com.javi.zero.core.navigation.ModuleScreenProvider

class ToolboxModule : ModuleScreenProvider {
    override val id = "toolbox"
    override val name = "Toolbox"
    override val description = "Herramientas para desarrolladores."
    override val category = "development"

    override val navigationItem = ModuleNavigationItem(
        route = id,
        label = "Toolbox",
        icon = Icons.Default.Build
    )

    @Composable
    override fun Content(modules: List<ModuleState>) {
        ToolboxScreen()
    }
}