package com.voicecloner.ai.presentation.auth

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

class RegistrationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RegistrationScreen()
        }
    }
}

@Composable
fun RegistrationScreen(
    modifier: Modifier = Modifier,
    onRegistrationSuccess: (() -> Unit)? = null
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var agreeTerms by remember { mutableStateOf(false) }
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
            Text(
                text = "VoiceCloner AI",
                modifier = Modifier
                    .padding(bottom = 32.dp),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayLarge
            )

            outlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(text = "Name") },
                placeholder = { Text(text = "Your name") },
                modifier = Modifier
                    .fillMaxWidth(260.dp)
                    .padding(bottom = 8.dp),
                singleLine = true
            )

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

            // Terms checkbox
            Box(modifier = Modifier
                .fillMaxWidth(260.dp)
                .padding(top = 8.dp)) {
                androidx.compose.material3.rememberCheckbox(
                    checked = agreeTerms,
                    onCheckedChange = { agreeTerms = it }
                )
                Text(
                    text = "I agree to the terms and conditions",
                    modifier = Modifier.padding(start = 8.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            if (showError) {
                Text(
                    text = "Please fill in all fields",
                    modifier = Modifier.colorError,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = {
                    if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && agreeTerms) {
                        onRegistrationSuccess?.invoke()
                    } else {
                        showError = true
                    }
                },
                modifier = Modifier
                    .width(260.dp)
                    .height(56.dp)
            ) {
                Text(text = "Register", color = MaterialTheme.colorScheme.onPrimary)
            }

            Spacer(modifier = Modifier.weight(1f))
            TextButton(
                onClick = { /* navigate to login */ }
            ) {
                Text(text = "Already have an account? Login")
            }
        }
    }
}