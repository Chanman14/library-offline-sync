package com.example.library.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("library-offline-sync", "engine ready=$ok ($message)") }
    }
}
