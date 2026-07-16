package com.composecraft.core.state

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Holds form field values and validation errors. */
class FormStateHolder<T>(
    initial: T,
    private val validate: (T) -> Map<String, String> = { emptyMap() },
) {
    private val _data = MutableStateFlow(initial)
    val data: StateFlow<T> = _data.asStateFlow()

    private val _errors = MutableStateFlow<Map<String, String>>(emptyMap())
    val errors: StateFlow<Map<String, String>> = _errors.asStateFlow()

    val isValid: Boolean get() = _errors.value.isEmpty()

    fun update(transform: (T) -> T) {
        _data.update(transform)
        _errors.value = validate(_data.value)
    }

    fun set(value: T) {
        _data.value = value
        _errors.value = validate(value)
    }

    fun validateNow(): Boolean {
        _errors.value = validate(_data.value)
        return _errors.value.isEmpty()
    }
}
