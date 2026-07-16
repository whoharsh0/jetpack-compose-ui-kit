package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.composecraft.ui.inputs.LabeledTextField
import com.composecraft.ui.theme.ComposeCraftTheme

/**
 * Ready-to-use login screen template. Copy the entire file into your app.
 */
@Composable
fun LoginScreen(
    onSignInClick: (email: String, password: String) -> Unit,
    onForgotPasswordClick: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Welcome back",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Sign in to continue to ComposeCraft",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp),
        )
        LabeledTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            placeholder = "you@company.com",
        )
        Spacer(modifier = Modifier.height(16.dp))
        LabeledTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            placeholder = "••••••••",
        )
        TextButton(
            onClick = onForgotPasswordClick,
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 4.dp),
        ) {
            Text("Forgot password?")
        }
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryGradientButton(
            text = "Sign in",
            onClick = { onSignInClick(email, password) },
            loading = isLoading,
        )
        Spacer(modifier = Modifier.height(12.dp))
        SecondaryOutlinedButton(
            text = "Create account",
            onClick = onSignUpClick,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    ComposeCraftTheme {
        LoginScreen(
            onSignInClick = { _, _ -> },
            onForgotPasswordClick = {},
            onSignUpClick = {},
        )
    }
}
