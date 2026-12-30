package com.javi.zero.core.modules

interface ZeroModule {
    val id: String
    val name: String
    val description: String

    val version: String
        get() = "1.0.0"
    val category: String
        get() = "general"
    val isCore: Boolean
        get() = false

    suspend fun onEnable() {}
    suspend fun onDisable() {}
}