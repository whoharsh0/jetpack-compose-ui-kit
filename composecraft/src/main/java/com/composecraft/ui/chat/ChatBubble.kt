package com.composecraft.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftColors
import com.composecraft.ui.theme.ComposeCraftTheme

/**
 * Chat message bubble aligned left (received) or right (sent).
 */
@Composable
fun ChatBubble(
    message: String,
    isSent: Boolean,
    modifier: Modifier = Modifier,
    timestamp: String? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = if (isSent) Alignment.End else Alignment.Start,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(if (isSent) 0.75f else 0.8f)
                .clip(
                    if (isSent) {
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = 16.dp,
                            bottomEnd = 4.dp,
                        )
                    } else {
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = 4.dp,
                            bottomEnd = 16.dp,
                        )
                    },
                )
                .background(
                    if (isSent) ComposeCraftColors.Indigo600 else MaterialTheme.colorScheme.surfaceVariant,
                )
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = if (isSent) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (timestamp != null) {
            Text(
                text = timestamp,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatBubblePreview() {
    ComposeCraftTheme {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ChatBubble(
                message = "Hey! Did you try the new ComposeCraft components?",
                isSent = false,
                timestamp = "10:24 AM",
            )
            ChatBubble(
                message = "Yes — copy-paste ready and they look great!",
                isSent = true,
                timestamp = "10:25 AM",
            )
        }
    }
}
