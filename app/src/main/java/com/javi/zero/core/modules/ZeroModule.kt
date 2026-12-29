package com.javi.zero.core.modules

data class ZeroModule(
    val id: String,
    val name: String,
    val description: String,
    val version: String = "1.0.0",
    val category: String = "general",
    val isEnabled: Boolean = false,
    val isCore: Boolean = false
)