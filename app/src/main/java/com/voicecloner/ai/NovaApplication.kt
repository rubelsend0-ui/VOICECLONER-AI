package com.voicecloner.ai

import android.app.Application
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel

class NovaApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialize Firebase/Google services
        MobileAds.initialize(this)

        CoroutineScope(Dispatchers.Main).launch {
            // Initialize any background tasks
        }
    }
}