package com.voicecloner.ai.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.FadeIn
import androidx.compose.foundation.Button
import androidx.compose.foundation.layout.align
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.rememberProportions
import androidx.compose.foundation.text.basic.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TextField
import androidx.compose.material3.outlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.fillParentMax
import androidx.compose.ui.layout.fillMaxWidth
import androidx.compose.ui.layout.fillMaxSize
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.foundation.text.keyboardActions
import com.voicecloner.ai.R

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginScreen()
        }
    }
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: (() -> Unit)? = null
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalSpacing = 16.dp
        ) {
            // App title
            Text(
                text = "VoiceCloner AI",
                modifier = Modifier
                    .padding(bottom = 32.dp),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayLarge
            )

            // Email field
            outlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text(text = "Email") },
                placeholder = { Text(text = "Enter your email") },
                modifier = Modifier
                    .fillMaxWidth(260.dp)
                    .padding(bottom = 8.dp),
                keyboardOptions = androidx.compose.ui.input.keyboard.KeyboardOptions(
                    keyboardType = androidx.compose.ui.input.keyboard.KeyboardType.EmailAddress
                ),
                singleLine = true
            )

            // Password field
            outlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(text = "Password") },
                placeholder = { Text(text = "Enter your password") },
                modifier = Modifier
                    .fillMaxWidth(260.dp)
                    .height(56.dp),
                isPassword = true,
                keyboardOptions = androidx.compose.ui.input.keyboard.KeyboardOptions(
                    keyboardType = androidx.compose.ui.input.keyboard.KeyboardType.Password
                ),
                singleLine = true
            )

            // Error message
            if (showError) {
                Text(
                    text = "Invalid email or password",
                    modifier = Modifier.colorError,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Login button
            Button(
                onClick = {
                    // Authenticate user
                    showError = true
                },
                modifier = Modifier
                    .width(260.dp)
                    .height(56.dp)
            ) {
                Text(text = "Login", color = MaterialTheme.colorScheme.onPrimary)
            }

            // Register link
            TextButton(
                onClick = {
                    // Navigate to registration
                }
            ) {
                Text(text = "Create account")
            }
        }
    }
}