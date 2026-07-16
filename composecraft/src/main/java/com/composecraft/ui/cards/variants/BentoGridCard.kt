package com.composecraft.ui.cards.variants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme

/** Bento-style asymmetric grid card layout. */
@Composable
fun BentoGridCard(
    largeTitle: String,
    largeSubtitle: String,
    smallItems: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f)
                .clip(ComposeCraftShapes.Large)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(24.dp),
        ) {
            Column {
                Text(largeTitle, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(largeSubtitle, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 8.dp))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            smallItems.take(2).forEach { (title, value) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(ComposeCraftShapes.Large)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(16.dp),
                ) {
                    Text(title, style = MaterialTheme.typography.labelLarge)
                    Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BentoGridCardPreview() {
    ComposeCraftTheme {
        BentoGridCard(
            largeTitle = "Dashboard",
            largeSubtitle = "Your weekly overview",
            smallItems = listOf("Users" to "12K", "Revenue" to "$48K"),
        )
    }
}
