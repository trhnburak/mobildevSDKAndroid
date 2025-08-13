package com.example.mobildevsdk.queue

import com.example.mobildevsdk.MobildevSDKEvent
import com.example.mobildevsdk.storage.EventStorage
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal class EventQueueManager(private val storage: EventStorage) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val mutex = Mutex()
    private var items: MutableList<MobildevSDKEvent> = mutableListOf()

    suspend fun asyncLoad() {
        val loaded = storage.load()
        mutex.withLock { items = loaded.toMutableList() }
    }

    fun add(event: MobildevSDKEvent) {
        scope.launch {
            mutex.withLock { items.add(event) }
            persist()
        }
    }

    fun markSuccess(id: String) {
        scope.launch {
            mutex.withLock { items.removeAll { it.id == id } }
            persist()
        }
    }

    fun markRetry(id: String) {
        scope.launch {
            mutex.withLock {
                val idx = items.indexOfFirst { it.id == id }
                if (idx != -1) items[idx] = items[idx].copy(attempts = items[idx].attempts + 1)
            }
            persist()
        }
    }

    fun snapshot(block: (List<MobildevSDKEvent>) -> Unit) {
        scope.launch {
            val copy = mutex.withLock { items.toList() }
            block(copy)
        }
    }

    private suspend fun persist() {
        val copy = mutex.withLock { items.toList() }
        storage.saveAll(copy)
    }
}