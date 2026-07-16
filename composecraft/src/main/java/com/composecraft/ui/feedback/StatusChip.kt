package com.composecraft.ui.feedback

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftTheme

enum class ChipStyle { Primary, Success, Warning, Error, Neutral }

/**
 * Status chip / badge — tags, filters, status labels.
 */
@Composable
fun StatusChip(
    text: String,
    modifier: Modifier = Modifier,
    style: ChipStyle = ChipStyle.Primary,
) {
    val (bg, fg) = when (style) {
        ChipStyle.Primary -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        ChipStyle.Success -> Color(0xFFD1FAE5) to Color(0xFF065F46)
        ChipStyle.Warning -> Color(0xFFFEF3C7) to Color(0xFF92400E)
        ChipStyle.Error -> Color(0xFFFEE2E2) to Color(0xFF991B1B)
        ChipStyle.Neutral -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Text(
        text = text,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        style = MaterialTheme.typography.labelLarge,
        color = fg,
    )
}

@Preview(showBackground = true)
@Composable
private fun StatusChipPreview() {
    ComposeCraftTheme {
        StatusChip(text = "Active", style = ChipStyle.Success)
    }
}
