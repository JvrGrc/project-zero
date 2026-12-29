package com.javi.zero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.javi.zero.core.navigation.ZeroNavigation
import com.javi.zero.core.viewmodel.ZeroViewModel
import com.javi.zero.core.viewmodel.ZeroViewModelFactory
import com.javi.zero.ui.theme.ZeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ZeroTheme {
                val appContainer = remember { ZeroAppContainer(applicationContext) }

                val factory = remember { ZeroViewModelFactory(appContainer.moduleController) }

                val viewModel: ZeroViewModel = viewModel(factory = factory)

                ZeroNavigation(viewModel)
            }
        }
    }
}