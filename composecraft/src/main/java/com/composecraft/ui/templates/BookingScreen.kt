package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.theme.ComposeCraftTheme

data class BookingSlot(val day: String, val time: String, val available: Boolean)

fun defaultBookingSlots() = listOf(
    BookingSlot("Mon 14", "9:00 AM", true),
    BookingSlot("Mon 14", "11:00 AM", true),
    BookingSlot("Mon 14", "2:00 PM", false),
    BookingSlot("Tue 15", "10:00 AM", true),
    BookingSlot("Tue 15", "3:00 PM", true),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    serviceName: String = "Design Consultation",
    slots: List<BookingSlot> = defaultBookingSlots(),
    onBook: (BookingSlot) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var selected by remember { mutableStateOf<BookingSlot?>(null) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Book") }) },
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(serviceName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Pick a time slot", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            LazyRow(contentPadding = PaddingValues(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(slots.filter { it.available }) { slot ->
                    AssistChip(
                        onClick = { selected = slot },
                        label = { Text("${slot.day} ${slot.time}") },
                    )
                }
            }
            selected?.let { slot ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Selected: ${slot.day} at ${slot.time}", style = MaterialTheme.typography.titleMedium)
                        PrimaryGradientButton(text = "Confirm booking", onClick = { onBook(slot) })
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun BookingScreenPreview() = ComposeCraftTheme { BookingScreen() }
