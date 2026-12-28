package com.javi.zero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.javi.zero.core.modules.ModuleManager
import com.javi.zero.core.navigation.ZeroNavigation
import com.javi.zero.modules.dashboard.DashboardScreen
import com.javi.zero.ui.theme.ZeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ZeroTheme {
                ZeroNavigation()
            }
        }
    }
}