package com.javi.zero.core.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.javi.zero.core.modules.ModuleController

class ZeroViewModelFactory (
    private val moduleController: ModuleController
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ZeroViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ZeroViewModel(moduleController) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}