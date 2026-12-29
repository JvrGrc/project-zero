package com.javi.zero.modules.management

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.javi.zero.core.modules.ModuleState
import com.javi.zero.ui.components.ZeroCard
import com.javi.zero.ui.components.ZeroScaffold
import com.javi.zero.ui.components.ZeroTopBar

@Composable
fun ModulesScreen(
    modules: List<ModuleState>,
    onModuleToggle: (String, Boolean) -> Unit
) {

    ZeroScaffold {

        ZeroTopBar(
            title = "Modules",
            subtitle = "Gestiona las funcionalidades de ZERO."
        )

        modules.forEach { module ->

            ZeroCard(
                modifier = Modifier.padding(vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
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

                    if (module.module.isCore) {
                        Text(
                            text = "CORE",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Switch(
                            checked = module.isEnabled,
                            onCheckedChange = { enabled ->
                                onModuleToggle(module.module.id, enabled)
                            }
                        )
                    }
                }
            }
        }
    }
}