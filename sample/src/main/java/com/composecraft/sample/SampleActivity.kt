package com.composecraft.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.composecraft.ui.templates.MasterAppFlowHost
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

/** End-to-end sample app using MasterAppFlowHost. */
class SampleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeCraftTheme(preset = ThemePreset.SAPPHIRE) {
                MasterAppFlowHost(
                    onAuthenticated = { },
                    onOrderPlaced = { },
                )
            }
        }
    }
}
