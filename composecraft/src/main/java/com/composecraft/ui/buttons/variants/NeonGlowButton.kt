package com.composecraft.ui.buttons.variants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

/** Cyberpunk neon glow button — pairs with [ThemePreset.NEON]. */
@Composable
fun NeonGlowButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    glowColor: Color = MaterialTheme.colorScheme.primary,
) {
    Box(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(4.dp)
                .clip(ComposeCraftShapes.Large)
                .background(glowColor.copy(alpha = 0.45f))
                .blur(12.dp),
        )
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .shadow(8.dp, ComposeCraftShapes.Large, ambientColor = glowColor, spotColor = glowColor)
                .clip(ComposeCraftShapes.Large)
                .background(
                    Brush.horizontalGradient(
                        listOf(glowColor.copy(alpha = 0.8f), glowColor),
                    ),
                ),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            contentPadding = PaddingValues(horizontal = 24.dp),
        ) {
            Text(
                text = text.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = Color.Black,
            )
        }
    }
}

@Preview
@Composable
private fun NeonGlowButtonPreview() {
    ComposeCraftTheme(preset = ThemePreset.NEON) {
        NeonGlowButton(text = "Launch", onClick = {})
    }
}
