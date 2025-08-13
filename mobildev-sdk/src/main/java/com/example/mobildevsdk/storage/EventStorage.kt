package com.example.mobildevsdk.storage

import android.content.Context
import com.example.mobildevsdk.MobildevSDKEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

internal class EventStorage(context: Context) {
    private val file = File(context.cacheDir, "analytics_events.json")
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun load(): List<MobildevSDKEvent> = withContext(Dispatchers.IO) {
        if (!file.exists()) return@withContext emptyList()
        runCatching { json.decodeFromString<List<MobildevSDKEvent>>(file.readText()) }
            .getOrElse { emptyList() }
    }

    suspend fun saveAll(events: List<MobildevSDKEvent>) = withContext(Dispatchers.IO) {
        runCatching { file.writeText(json.encodeToString(events)) }
    }
}