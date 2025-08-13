package com.example.mobildevsdk.network

import com.example.mobildevsdk.MobildevSDKConfig
import com.example.mobildevsdk.MobildevSDKEvent
import com.example.mobildevsdk.RetryPolicy
import com.example.mobildevsdk.queue.EventQueueManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

internal class NetworkDispatcher(
    private val client: OkHttpClient = OkHttpClient(),
    private val json: Json = Json
) {
    private var config: MobildevSDKConfig? = null

    fun setup(cfg: MobildevSDKConfig) {
        config = cfg
    }

    fun sendWithRetry(event: MobildevSDKEvent, queue: EventQueueManager, maxRetry: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            val ok = sendOnce(event)
            if (ok) {
                queue.markSuccess(event.id)
            } else {
                if (RetryPolicy.canRetry(event.attempts + 1, maxRetry)) {
                    queue.markRetry(event.id)
                    val delay = RetryPolicy.delayMillis(event.attempts + 1)
                    kotlinx.coroutines.delay(delay)
                    queue.snapshot { list ->
                        list.firstOrNull { it.id == event.id }?.let { sendWithRetry(it, queue, maxRetry) }
                    }
                }
            }
        }
    }

    private fun sendOnce(event: MobildevSDKEvent): Boolean {
        val cfg = config ?: return false
        val body = json.encodeToString(event)
            .toRequestBody("application/json".toMediaType())

        val req = Request.Builder()
            .url(cfg.endpoint)
            .post(body)
            .addHeader("X-API-Key", cfg.apiKey)
            .build()

        return runCatching { client.newCall(req).execute() }
            .map { it.isSuccessful }
            .getOrDefault(false)
    }
}