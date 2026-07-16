package com.composecraft.core.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

/** Debounced value — useful for search-as-you-type. */
@Composable
fun <T> rememberDebounced(value: T, delayMs: Long = 300L): T {
    var debounced by remember { mutableStateOf(value) }
    LaunchedEffect(value) {
        delay(delayMs)
        debounced = value
    }
    return debounced
}
