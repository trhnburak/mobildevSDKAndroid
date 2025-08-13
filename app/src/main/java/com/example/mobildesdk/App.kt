package com.example.mobildesdk

import android.app.Application
import com.example.mobildevsdk.MobildevSDKClient
import com.example.mobildevsdk.MobildevSDKConfig

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val cfg = MobildevSDKConfig(
            apiKey = "your-key",
            endpoint = "https://api.example.com/track",
            flushAtLaunch = true,
            maxRetryCount = 3
        )
        MobildevSDKClient.initialize(this, cfg)
        MobildevSDKClient.trackScreen("Home")
        MobildevSDKClient.trackClick("exampleButton")
    }
}