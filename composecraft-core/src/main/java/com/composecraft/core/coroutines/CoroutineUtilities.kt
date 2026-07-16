package com.composecraft.core.coroutines

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

object CoroutineUtilities {
    suspend fun <T> retry(
        times: Int = 3,
        initialDelayMs: Long = 500,
        factor: Double = 2.0,
        block: suspend () -> T,
    ): T {
        var currentDelay = initialDelayMs
        repeat(times - 1) {
            runCatching { return block() }
            delay(currentDelay)
            currentDelay = (currentDelay * factor).toLong()
        }
        return block()
    }

    suspend fun <T> withTimeoutOrNull(timeoutMs: Long, block: suspend () -> T): T? =
        runCatching { withTimeout(timeoutMs) { block() } }.getOrNull()

    fun <T> ticker(intervalMs: Long, value: T): Flow<T> = flow {
        while (true) {
            emit(value)
            delay(intervalMs)
        }
    }

    fun exponentialBackoffDelay(attempt: Int, baseMs: Long = 1000, maxMs: Long = 30_000): Long {
        val delay = (baseMs * Math.pow(2.0, attempt.toDouble())).toLong()
        return delay.coerceAtMost(maxMs)
    }
}
