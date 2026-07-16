package com.composecraft.ui.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.theme.ComposeCraftColors
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun PromoBannerCard(
    title: String,
    subtitle: String,
    actionLabel: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(listOf(ComposeCraftColors.GradientStart, ComposeCraftColors.GradientEnd)),
                ComposeCraftShapes.Large,
            )
            .padding(24.dp),
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
        Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f), modifier = Modifier.padding(top = 8.dp))
        PrimaryGradientButton(text = actionLabel, onClick = onAction, modifier = Modifier.padding(top = 16.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun PromoBannerCardPreview() {
    ComposeCraftTheme {
        PromoBannerCard("Summer sale", "30% off all templates", "Shop now", onAction = {})
    }
}
