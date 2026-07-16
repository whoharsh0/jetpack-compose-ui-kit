package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.buttons.SecondaryOutlinedButton
import com.composecraft.ui.cards.ImageOverlayCard
import com.composecraft.ui.theme.ComposeCraftColors
import com.composecraft.ui.theme.ComposeCraftTheme

data class OnboardingPage(
    val title: String,
    val description: String,
)

/**
 * Multi-step onboarding template with hero card and next/get-started CTAs.
 */
@Composable
fun OnboardingScreen(
    pages: List<OnboardingPage>,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var currentPage by remember { mutableIntStateOf(0) }
    val isLastPage = currentPage == pages.lastIndex
    val page = pages[currentPage]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        ImageOverlayCard(
            title = page.title,
            subtitle = page.description,
            gradientColors = when (currentPage % 3) {
                0 -> listOf(ComposeCraftColors.GradientStart, ComposeCraftColors.GradientEnd)
                1 -> listOf(ComposeCraftColors.Teal500, ComposeCraftColors.GradientAccentEnd)
                else -> listOf(ComposeCraftColors.Coral500, ComposeCraftColors.Coral300)
            },
            height = 220.dp,
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
        Text(
            text = page.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp, bottom = 32.dp),
        )
        Spacer(modifier = Modifier.weight(1f))
        PrimaryGradientButton(
            text = if (isLastPage) "Get started" else "Next",
            onClick = {
                if (isLastPage) {
                    onFinish()
                } else {
                    currentPage++
                }
            },
        )
        if (!isLastPage) {
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryOutlinedButton(text = "Skip", onClick = onFinish)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    ComposeCraftTheme {
        OnboardingScreen(
            pages = listOf(
                OnboardingPage("Build faster", "Copy-paste beautiful Compose components."),
                OnboardingPage("Ship with confidence", "Production-ready templates included."),
                OnboardingPage("Customize freely", "One file per component — yours to own."),
            ),
            onFinish = {},
        )
    }
}
