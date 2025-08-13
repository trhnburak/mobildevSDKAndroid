package com.example.mobildevsdk

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class MobildevSDKEvent(
    val id: String = UUID.randomUUID().toString(),
    val type: String,
    val name: String,
    val ts: Long = System.currentTimeMillis(),
    val attempts: Int = 0
)