package com.composecraft.core.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composecraft.core.network.safeApiCall
import com.composecraft.core.result.ApiResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Base ViewModel with [ApiResult] state helpers — extend for your screens.
 */
abstract class BaseViewModel : ViewModel() {

    protected fun <T> MutableStateFlow<ApiResult<T>>.launchApi(
        block: suspend () -> T,
    ) {
        viewModelScope.launch {
            value = ApiResult.Loading
            value = when (val result = safeApiCall { block() }) {
                is ApiResult.Success -> ApiResult.Success(result.data)
                is ApiResult.Error -> ApiResult.Error(result.message, result.code, result.cause)
                ApiResult.Loading -> ApiResult.Loading
            }
        }
    }

    protected fun <T> stateFlow(initial: ApiResult<T> = ApiResult.Loading): MutableStateFlow<ApiResult<T>> =
        MutableStateFlow(initial)
}

/** Example auth ViewModel template. */
class AuthViewModel : BaseViewModel() {
    private val _signInState = stateFlow<Unit>()
    val signInState: StateFlow<ApiResult<Unit>> = _signInState.asStateFlow()

    fun signIn(email: String, password: String) {
        _signInState.launchApi {
            require(email.isNotBlank() && password.length >= 6) { "Invalid credentials" }
            // Replace with real API call
        }
    }
}
