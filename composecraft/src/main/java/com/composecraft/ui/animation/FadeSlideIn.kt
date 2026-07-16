package com.composecraft.ui.animation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class SlideDirection { UP, DOWN, LEFT, RIGHT }

/** Fade + slide entrance — drop-in animation wrapper. */
@Composable
fun FadeSlideIn(
    visible: Boolean,
    modifier: Modifier = Modifier,
    direction: SlideDirection = SlideDirection.UP,
    durationMs: Int = 400,
    content: @Composable () -> Unit,
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = fadeIn(tween(durationMs)) + when (direction) {
            SlideDirection.UP -> slideInVertically(tween(durationMs)) { it / 2 }
            SlideDirection.DOWN -> slideInVertically(tween(durationMs)) { -it / 2 }
            SlideDirection.LEFT -> slideInHorizontally(tween(durationMs)) { it / 2 }
            SlideDirection.RIGHT -> slideInHorizontally(tween(durationMs)) { -it / 2 }
        },
        exit = fadeOut(tween(durationMs / 2)) + when (direction) {
            SlideDirection.UP -> slideOutVertically(tween(durationMs / 2)) { it / 2 }
            SlideDirection.DOWN -> slideOutVertically(tween(durationMs / 2)) { -it / 2 }
            SlideDirection.LEFT -> slideOutHorizontally(tween(durationMs / 2)) { it / 2 }
            SlideDirection.RIGHT -> slideOutHorizontally(tween(durationMs / 2)) { -it / 2 }
        },
    ) {
        content()
    }
}
