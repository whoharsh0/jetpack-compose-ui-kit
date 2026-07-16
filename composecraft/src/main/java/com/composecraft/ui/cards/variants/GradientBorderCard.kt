package com.composecraft.ui.cards.variants

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftColors
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun GradientBorderCard(
    title: String,
    body: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(ComposeCraftShapes.Large)
            .border(
                2.dp,
                Brush.linearGradient(
                    listOf(ComposeCraftColors.GradientStart, ComposeCraftColors.GradientEnd),
                ),
                ComposeCraftShapes.Large,
            )
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(body, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun GradientBorderCardPreview() {
    ComposeCraftTheme {
        GradientBorderCard("Gradient Border", "Vivid outline card")
    }
}
