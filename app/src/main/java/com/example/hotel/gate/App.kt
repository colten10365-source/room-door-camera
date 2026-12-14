package com.example.hotel.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("room-door-camera", "engine ready=$ok ($message)") }
    }
}
