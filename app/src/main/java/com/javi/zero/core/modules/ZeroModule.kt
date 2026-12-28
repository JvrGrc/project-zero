package com.javi.zero.core.modules

data class ZeroModule(
    val id: String,
    val name: String,
    val description: String,
    val isEnabled: Boolean = false
)