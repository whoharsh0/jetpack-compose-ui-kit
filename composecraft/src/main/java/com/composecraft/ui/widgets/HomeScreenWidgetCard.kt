package com.composecraft.ui.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftTheme

/** Widget-style stats card — use as Glance widget reference layout. */
@Composable
fun HomeScreenWidgetCard(
    components: String = "117",
    utilities: String = "180",
    themes: String = "100",
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("ComposeCraft", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("$components components · $utilities utilities · $themes themes", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview
@Composable
private fun HomeScreenWidgetCardPreview() = ComposeCraftTheme { HomeScreenWidgetCard() }
