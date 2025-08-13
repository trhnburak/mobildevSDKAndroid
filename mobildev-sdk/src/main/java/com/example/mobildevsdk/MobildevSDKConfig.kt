package com.example.mobildevsdk

data class MobildevSDKConfig (
    val apiKey: String,
    val endpoint: String,
    val flushAtLaunch: Boolean = true,
    val maxRetryCount: Int = 3
)
