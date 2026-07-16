package com.composecraft.core.offline

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.ArrayDeque

/** Simple in-memory offline action queue. */
class OfflineQueue<T>(private val maxSize: Int = 100) {
    private val queue = ArrayDeque<T>()
    private val mutex = Mutex()

    suspend fun enqueue(action: T): Boolean = mutex.withLock {
        if (queue.size >= maxSize) return false
        queue.addLast(action)
        true
    }

    suspend fun dequeue(): T? = mutex.withLock {
        if (queue.isEmpty()) null else queue.removeFirst()
    }

    suspend fun peekAll(): List<T> = mutex.withLock { queue.toList() }

    suspend fun clear() = mutex.withLock { queue.clear() }

    suspend fun size(): Int = mutex.withLock { queue.size }
}
