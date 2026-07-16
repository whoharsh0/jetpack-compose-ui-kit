package com.composecraft.core.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object ComposeUtilities {
    @Composable
    fun rememberPrevious(value: Boolean): Boolean? {
        var previous by remember { mutableStateOf<Boolean?>(null) }
        LaunchedEffect(value) {
            previous = value
        }
        return previous
    }

    @Composable
    fun Dp.toPx(): Float = with(LocalDensity.current) { toPx() }

    @Composable
    fun Float.pxToDp(): Dp = with(LocalDensity.current) { toDp() }

    fun lerpDp(start: Dp, end: Dp, fraction: Float): Dp =
        start + (end - start) * fraction

    fun Boolean?.orFalse(): Boolean = this == true
    fun Boolean?.orTrue(): Boolean = this != false

    @Composable
    fun LaunchOnce(key: Any? = Unit, block: suspend () -> Unit) {
        LaunchedEffect(key) { block() }
    }
}
