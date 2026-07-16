package com.composecraft.core.state

sealed class ResourceState<out T> {
    data object Idle : ResourceState<Nothing>()
    data object Loading : ResourceState<Nothing>()
    data class Success<T>(val data: T) : ResourceState<T>()
    data class Error(val message: String) : ResourceState<Nothing>()
}

inline fun <T> ResourceState<T>.onSuccess(action: (T) -> Unit): ResourceState<T> {
    if (this is ResourceState.Success) action(data)
    return this
}

inline fun <T> ResourceState<T>.onError(action: (String) -> Unit): ResourceState<T> {
    if (this is ResourceState.Error) action(message)
    return this
}
