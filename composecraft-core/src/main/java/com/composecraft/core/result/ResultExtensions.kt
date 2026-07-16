package com.composecraft.core.result

import com.composecraft.core.state.ResourceState

fun <T> ApiResult<T>.getOrDefault(default: T): T = getOrNull() ?: default

fun <T> ApiResult<T>.toResourceState(): ResourceState<T> = when (this) {
    is ApiResult.Success -> ResourceState.Success(data)
    is ApiResult.Error -> ResourceState.Error(message)
    ApiResult.Loading -> ResourceState.Loading
}

fun <T> ResourceState<T>.isLoading(): Boolean = this is ResourceState.Loading
fun <T> ResourceState<T>.isSuccess(): Boolean = this is ResourceState.Success
fun <T> ResourceState<T>.isError(): Boolean = this is ResourceState.Error

inline fun <T, R> ResourceState<T>.mapResource(transform: (T) -> R): ResourceState<R> = when (this) {
    is ResourceState.Success -> ResourceState.Success(transform(data))
    is ResourceState.Error -> ResourceState.Error(message)
    ResourceState.Idle -> ResourceState.Idle
    ResourceState.Loading -> ResourceState.Loading
}

fun <T> ApiResult<T>.fold(
    onLoading: () -> T? = { null },
    onError: (ApiResult.Error) -> T? = { null },
    onSuccess: (T) -> T,
): T? = when (this) {
    ApiResult.Loading -> onLoading()
    is ApiResult.Error -> onError(this)
    is ApiResult.Success -> onSuccess(data)
}
