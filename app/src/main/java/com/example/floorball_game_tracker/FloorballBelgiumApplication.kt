package com.example.floorball_game_tracker

import android.app.Application
import timber.log.Timber

class FloorballBelgiumApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
    }
}
