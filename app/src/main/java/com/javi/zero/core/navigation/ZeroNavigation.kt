package com.javi.zero.core.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.javi.zero.core.viewmodel.ZeroViewModel
import com.javi.zero.modules.ModuleRegistry
import com.javi.zero.modules.management.ModulesScreen

@Composable
fun ZeroNavigation(viewModel: ZeroViewModel) {
    val screenProviders = ModuleRegistry.getScreenProviders()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF1C2333)
            ) {
                NavigationBarItem(
                    selected = viewModel.currentScreen == "dashboard",
                    onClick = {
                        viewModel.navigateTo("dashboard")
                    },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Dashboard")
                    },
                    label = { Text("Dashboard") }
                )

                NavigationBarItem(
                    selected = viewModel.currentScreen == "modules",
                    onClick = {
                        viewModel.navigateTo("modules")
                    },
                    icon = {
                        Icon(Icons.Default.Apps, contentDescription = "Modules")
                    },
                    label = { Text("Modules") }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            if (viewModel.currentScreen == "modules") {
                ModulesScreen(
                    modules = viewModel.modules,
                    onModuleToggle = { id , enabled ->
                        viewModel.toggleModule(id, enabled)
                    }
                )
            } else {
                val provider = screenProviders.firstOrNull{ screen ->
                    screen.id == viewModel.currentScreen
                }

                val moduleState = viewModel.modules.firstOrNull {
                    it.module.id == viewModel.currentScreen
                }

                if (provider != null && moduleState?.isEnabled == true && moduleState.isActive) {
                    provider.Content(
                        modules = viewModel.modules.filter { it.isEnabled && it.isActive }
                    )
                } else {
                    Text("La pantalla solicitada no está disponible")
                }
            }
        }
    }
}