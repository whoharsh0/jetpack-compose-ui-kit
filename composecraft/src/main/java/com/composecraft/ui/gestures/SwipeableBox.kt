package com.composecraft.ui.gestures

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

enum class SwipeDirection { LEFT, RIGHT, UP, DOWN }

/**
 * Swipeable container — detects swipe in four directions and fires callbacks.
 *
 * ```
 * SwipeableBox(
 *     onSwipeLeft = { deleteItem() },
 *     onSwipeRight = { archiveItem() },
 * ) { CardContent() }
 * ```
 */
@Composable
fun SwipeableBox(
    onSwipeLeft: (() -> Unit)? = null,
    onSwipeRight: (() -> Unit)? = null,
    onSwipeUp: (() -> Unit)? = null,
    onSwipeDown: (() -> Unit)? = null,
    swipeThreshold: Float = 120f,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    var totalX by remember { mutableFloatStateOf(0f) }
    var totalY by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = modifier
            .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        when {
                            totalX < -swipeThreshold && onSwipeLeft != null -> {
                                onSwipeLeft()
                            }
                            totalX > swipeThreshold && onSwipeRight != null -> {
                                onSwipeRight()
                            }
                            totalY < -swipeThreshold && onSwipeUp != null -> {
                                onSwipeUp()
                            }
                            totalY > swipeThreshold && onSwipeDown != null -> {
                                onSwipeDown()
                            }
                        }
                        totalX = 0f
                        totalY = 0f
                        scope.launch {
                            offsetX.animateTo(0f, tween(200))
                            offsetY.animateTo(0f, tween(200))
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        totalX += dragAmount.x
                        totalY += dragAmount.y
                        scope.launch {
                            offsetX.snapTo(totalX)
                            offsetY.snapTo(totalY)
                        }
                    },
                )
            },
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
