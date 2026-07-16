package com.composecraft.ui.cards.variants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

@Composable
fun LuxuryGoldCard(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(ComposeCraftShapes.Large)
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF1A1A1A), Color(0xFF2D2D2D), Color(0xFF1A1A1A)),
                ),
            )
            .padding(28.dp),
    ) {
        Text(
            title,
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFFD4AF37),
            fontWeight = FontWeight.Bold,
        )
        Text(
            subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFFF5F5DC),
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}

@Preview
@Composable
private fun LuxuryGoldCardPreview() {
    ComposeCraftTheme(preset = ThemePreset.LUXURY) {
        LuxuryGoldCard("Premium", "Exclusive member access")
    }
}
