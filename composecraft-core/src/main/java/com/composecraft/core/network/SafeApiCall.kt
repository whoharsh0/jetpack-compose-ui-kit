package com.composecraft.core.network

import com.composecraft.core.result.ApiResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

/**
 * Safe API call wrapper — catches network errors and returns [ApiResult].
 *
 * ```
 * suspend fun fetchUsers() = safeApiCall { api.getUsers() }
 * ```
 */
suspend fun <T> safeApiCall(
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    apiCall: suspend () -> T,
): ApiResult<T> = withContext(dispatcher) {
    try {
        ApiResult.Success(apiCall())
    } catch (e: HttpException) {
        ApiResult.Error(
            message = e.message ?: "HTTP ${e.code()}",
            code = e.code(),
            cause = e,
        )
    } catch (_: SocketTimeoutException) {
        ApiResult.Error(message = "Request timed out. Check your connection.")
    } catch (_: IOException) {
        ApiResult.Error(message = "Network error. Please try again.")
    } catch (e: Exception) {
        ApiResult.Error(message = e.message ?: "Unknown error", cause = e)
    }
}
