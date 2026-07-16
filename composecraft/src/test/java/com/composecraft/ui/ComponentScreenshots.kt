package com.composecraft.ui

import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.buttons.RatingBar
import com.composecraft.ui.cards.MetricCard
import com.composecraft.ui.cards.ProfileCard
import com.composecraft.ui.feedback.OfflineBanner
import com.composecraft.ui.layout.SkeletonBox
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset
import com.composecraft.ui.widgets.HomeScreenWidgetCard
import org.junit.Rule
import org.junit.Test

class ComponentScreenshots {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5,
        theme = "android:Theme.Material.Light.NoActionBar",
    )

    @Test fun primaryGradientButton() {
        paparazzi.snapshot {
            ComposeCraftTheme { PrimaryGradientButton(text = "Get Started", onClick = {}) }
        }
    }

    @Test fun profileCard() {
        paparazzi.snapshot {
            ComposeCraftTheme {
                ProfileCard(name = "Alex Morgan", role = "Developer", initials = "AM", verified = true)
            }
        }
    }

    @Test fun metricCard() {
        paparazzi.snapshot {
            ComposeCraftTheme { MetricCard("Revenue", "$48K", delta = "+12%") }
        }
    }

    @Test fun ratingBar() {
        paparazzi.snapshot {
            ComposeCraftTheme { RatingBar(rating = 4, onRatingChange = {}) }
        }
    }

    @Test fun skeletonBox() {
        paparazzi.snapshot {
            ComposeCraftTheme { SkeletonBox() }
        }
    }

    @Test fun offlineBanner() {
        paparazzi.snapshot {
            ComposeCraftTheme { OfflineBanner() }
        }
    }

    @Test fun widgetCard() {
        paparazzi.snapshot {
            ComposeCraftTheme { HomeScreenWidgetCard() }
        }
    }

    @Test fun bohoThemeButton() {
        paparazzi.snapshot {
            ComposeCraftTheme(preset = ThemePreset.BOHO) {
                PrimaryGradientButton(text = "Boho", onClick = {})
            }
        }
    }
}
