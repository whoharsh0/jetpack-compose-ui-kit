package com.composecraft.ui.pagination

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftTheme

/** Dot page indicator for carousels and onboarding. */
@Composable
fun DotPageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = androidx.compose.material3.MaterialTheme.colorScheme.primary,
    inactiveColor: Color = androidx.compose.material3.MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(pageCount.coerceAtMost(12)) { index ->
            Box(
                modifier = Modifier
                    .size(if (index == currentPage) 10.dp else 8.dp)
                    .clip(CircleShape)
                    .background(if (index == currentPage) activeColor else inactiveColor),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DotPageIndicatorPreview() {
    ComposeCraftTheme {
        DotPageIndicator(pageCount = 5, currentPage = 2)
    }
}
