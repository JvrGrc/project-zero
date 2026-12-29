package com.javi.zero.modules.dashboard

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.javi.zero.core.modules.ModuleState
import com.javi.zero.ui.components.ZeroCard
import com.javi.zero.ui.components.ZeroScaffold
import com.javi.zero.ui.components.ZeroTopBar

@Composable
fun DashboardScreen(modules: List<ModuleState>) {

    ZeroScaffold {

        ZeroTopBar(
            title = "Dashboard",
            subtitle = "Un núcleo. Infinitas posibilidades."
        )

        Text(
            text = "Tus módulos",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (modules.isEmpty()) {
            Text(
                text = "No tienes módulos activos.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            modules.forEach { module ->

                ZeroCard (
                    modifier = Modifier.padding(vertical = 6.dp)
                ) {
                    Text(
                        text = module.module.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = module.module.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}