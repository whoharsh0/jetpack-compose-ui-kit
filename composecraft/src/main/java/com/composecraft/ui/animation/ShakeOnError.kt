package com.composecraft.ui.animation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/** Shake animation for error states (wrong password, invalid input). */
@Composable
fun ShakeOnError(
    trigger: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit,
) {
    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        if (trigger) {
            repeat(3) {
                offsetX.animateTo(12f, spring(stiffness = Spring.StiffnessHigh))
                offsetX.animateTo(-12f, spring(stiffness = Spring.StiffnessHigh))
            }
            offsetX.animateTo(0f)
        }
    }

    content(
        Modifier.graphicsLayer { translationX = offsetX.value }.then(modifier),
    )
}
