package com.composecraft.core.state

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Optimistic UI — show pending change until server confirms or rolls back. */
class OptimisticUiHelper<T>(
    initial: T,
) {
    private val _display = MutableStateFlow(initial)
    val display: StateFlow<T> = _display.asStateFlow()

    private var confirmed: T = initial

    fun applyOptimistic(value: T) {
        _display.value = value
    }

    fun confirm(value: T) {
        confirmed = value
        _display.value = value
    }

    fun rollback() {
        _display.value = confirmed
    }
}
