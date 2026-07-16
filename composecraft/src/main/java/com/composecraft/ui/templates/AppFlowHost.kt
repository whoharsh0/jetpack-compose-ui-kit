package com.composecraft.ui.templates

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

private object AppRoutes {
    const val ONBOARDING = "app/onboarding"
    const val AUTH = "app/auth"
    const val HOME = "app/home"
}

/**
 * Full app starter flow: Onboarding → Auth → Home Dashboard.
 * One composable — entire first-run + auth + main experience.
 */
@Composable
fun AppFlowHost(
    modifier: Modifier = Modifier,
    preset: ThemePreset = ThemePreset.DEFAULT,
    userName: String = "Alex",
    onboardingPages: List<OnboardingPage> = defaultOnboardingPages(),
    onAuthenticated: () -> Unit = {},
) {
    ComposeCraftTheme(preset = preset) {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = AppRoutes.ONBOARDING,
            modifier = modifier,
        ) {
            composable(AppRoutes.ONBOARDING) {
                OnboardingScreen(
                    pages = onboardingPages,
                    onFinish = { navController.navigate(AppRoutes.AUTH) },
                )
            }
            composable(AppRoutes.AUTH) {
                AuthFlowHost(
                    preset = preset,
                    onAuthenticated = {
                        onAuthenticated()
                        navController.navigate(AppRoutes.HOME) {
                            popUpTo(AppRoutes.ONBOARDING) { inclusive = true }
                        }
                    },
                )
            }
            composable(AppRoutes.HOME) {
                HomeDashboardScreen(userName = userName)
            }
        }
    }
}

fun defaultOnboardingPages() = listOf(
    OnboardingPage("Welcome to ComposeCraft", "Copy-paste beautiful UI components."),
    OnboardingPage("Pick from 100 themes", "Switch your entire app palette instantly."),
    OnboardingPage("Ship faster", "Templates, network layer, and gestures included."),
)
