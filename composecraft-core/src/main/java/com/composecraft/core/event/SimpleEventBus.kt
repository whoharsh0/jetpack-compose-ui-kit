package com.composecraft.core.event

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/** Lightweight in-app event bus for decoupled UI signals. */
class SimpleEventBus<T> {
    private val _events = MutableSharedFlow<T>(extraBufferCapacity = 16)
    val events: SharedFlow<T> = _events.asSharedFlow()

    fun emit(event: T) {
        _events.tryEmit(event)
    }
}
