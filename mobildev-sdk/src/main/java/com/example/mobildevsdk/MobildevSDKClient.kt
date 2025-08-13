package com.example.mobildevsdk

import android.content.Context
import com.example.mobildevsdk.network.NetworkDispatcher
import com.example.mobildevsdk.queue.EventQueueManager
import com.example.mobildevsdk.storage.EventStorage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object MobildevSDKClient {
    private var config: MobildevSDKConfig? = null
    private lateinit var queue: EventQueueManager
    private val dispatcher = NetworkDispatcher()

    fun initialize(context: Context, config: MobildevSDKConfig) {
        this.config = config
        queue = EventQueueManager(EventStorage(context.applicationContext))
        CoroutineScope(Dispatchers.Default).launch {
            queue.asyncLoad()
            if (config.flushAtLaunch) flush()
        }
        dispatcher.setup(config)
    }

    fun trackClick(name: String) = track("click", name)
    fun trackScreen(name: String) = track("screen_view", name)

    private fun track(type: String, name: String) {
        val e = MobildevSDKEvent(type = type, name = name)
        queue.add(e)
        dispatcher.sendWithRetry(e, queue, config?.maxRetryCount ?: 3)
        println("Tracked event: $e")
    }

    fun flush() {
        queue.snapshot { items ->
            val max = config?.maxRetryCount ?: 3
            items.forEach { dispatcher.sendWithRetry(it, queue, max) }
        }
    }
}