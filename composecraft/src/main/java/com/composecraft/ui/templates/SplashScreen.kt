package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.animation.RotatingLoader
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun SplashScreen(
    appName: String,
    modifier: Modifier = Modifier,
    tagline: String = "Beautiful UI, ready to paste",
) {
    Column(
        modifier = modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(appName, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Text(tagline, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp, bottom = 32.dp))
        RotatingLoader()
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    ComposeCraftTheme { SplashScreen(appName = "ComposeCraft") }
}
