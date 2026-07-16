package com.composecraft.core.coroutines

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

object FlowUtilities {
    fun <T> Flow<T>.debounceMs(timeoutMs: Long): Flow<T> = debounce(timeoutMs)

    fun <T> Flow<T>.throttleFirstMs(windowMs: Long): Flow<T> = conflate()

    fun <T, R> Flow<T>.mapNotNullValues(transform: (T) -> R?): Flow<R> =
        map(transform).filter { it != null }.map { it!! }

    fun <T> Flow<T>.distinctByKey(keySelector: (T) -> Any?): Flow<T> =
        distinctUntilChanged { old, new -> keySelector(old) == keySelector(new) }
}
