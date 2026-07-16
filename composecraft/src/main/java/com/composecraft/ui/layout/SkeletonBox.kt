package com.composecraft.ui.layout

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    height: Dp = 16.dp,
) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val offset by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Restart),
        label = "offset",
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(ComposeCraftShapes.Medium)
            .background(
                Brush.linearGradient(
                    listOf(Color.LightGray.copy(0.3f), Color.LightGray.copy(0.6f), Color.LightGray.copy(0.3f)),
                    start = Offset(offset - 200f, 0f),
                    end = Offset(offset, 0f),
                ),
            ),
    )
}

@Preview(showBackground = true)
@Composable
private fun SkeletonBoxPreview() {
    ComposeCraftTheme { SkeletonBox(height = 48.dp) }
}
