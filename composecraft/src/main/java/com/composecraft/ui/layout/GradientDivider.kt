package com.composecraft.ui.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftColors

/** Gradient horizontal divider — section separator with flair. */
@Composable
fun GradientDivider(
    modifier: Modifier = Modifier,
    height: Dp = 2.dp,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(
                Brush.horizontalGradient(
                    listOf(
                        ComposeCraftColors.GradientStart.copy(alpha = 0f),
                        ComposeCraftColors.GradientStart,
                        ComposeCraftColors.GradientEnd,
                        ComposeCraftColors.GradientEnd.copy(alpha = 0f),
                    ),
                ),
            ),
    )
}
