package com.composecraft.core.repository

import com.composecraft.core.result.ApiResult
import com.composecraft.core.network.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * UI-friendly resource state for Flow-based repositories.
 */
sealed class Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    data object Loading : Resource<Nothing>()
}

/**
 * Base repository with [safeApiCall] helpers — extend for your data layer.
 */
abstract class BaseRepository {

    protected suspend fun <T> execute(block: suspend () -> T): ApiResult<T> =
        safeApiCall { block() }

    protected fun <T> flowResource(block: suspend () -> T): Flow<Resource<T>> = flow {
        emit(Resource.Loading)
        when (val result = safeApiCall { block() }) {
            is ApiResult.Success -> emit(Resource.Success(result.data))
            is ApiResult.Error -> emit(Resource.Error(result.message))
            ApiResult.Loading -> emit(Resource.Loading)
        }
    }
}
