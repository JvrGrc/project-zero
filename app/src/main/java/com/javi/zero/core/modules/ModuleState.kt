package com.javi.zero.core.modules

data class ModuleState (
    val module: ZeroModule,
    val isEnabled: Boolean,
    val isActive: Boolean = false
)