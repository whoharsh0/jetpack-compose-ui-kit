package com.composecraft.ui.layout

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.theme.ComposeCraftTheme
import kotlinx.coroutines.delay

@Composable
fun CountdownDisplay(
    totalSeconds: Long,
    modifier: Modifier = Modifier,
    onFinished: () -> Unit = {},
) {
    var remaining by remember(totalSeconds) { mutableLongStateOf(totalSeconds) }
    LaunchedEffect(totalSeconds) {
        while (remaining > 0) {
            delay(1000)
            remaining--
        }
        onFinished()
    }
    val minutes = remaining / 60
    val seconds = remaining % 60
    Text(
        text = "%02d:%02d".format(minutes, seconds),
        modifier = modifier,
        style = MaterialTheme.typography.displaySmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
    )
}

@Preview(showBackground = true)
@Composable
private fun CountdownDisplayPreview() {
    ComposeCraftTheme { CountdownDisplay(totalSeconds = 125) }
}
