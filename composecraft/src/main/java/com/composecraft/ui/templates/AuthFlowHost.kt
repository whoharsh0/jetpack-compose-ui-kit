package com.composecraft.ui.templates

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

private object AuthRoutes {
    const val LOGIN = "auth/login"
    const val SIGNUP = "auth/signup"
    const val FORGOT = "auth/forgot"
}

/**
 * Complete wired auth flow — Login → Sign Up → Forgot Password.
 * Drop into your app and pass [onAuthenticated] when sign-in succeeds.
 *
 * ```
 * AuthFlowHost(
 *     preset = ThemePreset.DEFAULT,
 *     onAuthenticated = { navController.navigate("home") },
 * )
 * ```
 */
@Composable
fun AuthFlowHost(
    onAuthenticated: () -> Unit,
    modifier: Modifier = Modifier,
    preset: ThemePreset = ThemePreset.DEFAULT,
) {
    ComposeCraftTheme(preset = preset) {
        val navController = rememberNavController()
        var isLoading by remember { mutableStateOf(false) }

        NavHost(
            navController = navController,
            startDestination = AuthRoutes.LOGIN,
            modifier = modifier,
        ) {
            composable(AuthRoutes.LOGIN) {
                LoginScreen(
                    onSignInClick = { _, _ ->
                        isLoading = true
                        onAuthenticated()
                    },
                    onForgotPasswordClick = { navController.navigate(AuthRoutes.FORGOT) },
                    onSignUpClick = { navController.navigate(AuthRoutes.SIGNUP) },
                    isLoading = isLoading,
                )
            }
            composable(AuthRoutes.SIGNUP) {
                SignUpScreen(
                    onSignUpClick = { _, _, _ ->
                        isLoading = true
                        onAuthenticated()
                    },
                    onSignInClick = { navController.popBackStack() },
                    isLoading = isLoading,
                )
            }
            composable(AuthRoutes.FORGOT) {
                ForgotPasswordScreen(
                    onResetClick = { navController.popBackStack() },
                    onBackToLogin = { navController.popBackStack() },
                )
            }
        }
    }
}
