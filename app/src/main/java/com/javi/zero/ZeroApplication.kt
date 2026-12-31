package com.javi.zero

import android.app.Application

class ZeroApplication : Application() {
    lateinit var appContainer: ZeroAppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        appContainer = ZeroAppContainer(this)
    }
}