package com.example.sysmon

import android.app.Application

class App : Application() {
    lateinit var settings: Settings
        private set

    override fun onCreate() {
        super.onCreate()
        settings = Settings(this)
    }
}