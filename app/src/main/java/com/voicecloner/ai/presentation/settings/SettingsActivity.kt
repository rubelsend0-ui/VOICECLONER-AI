package com.voicecloner.ai.presentation.settings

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
import androidx.compose.material3.Switch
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
import com.voicecloner.ai.R

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SettingsScreen()
        }
    }
}

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

    // Settings state
    var darkMode by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }
    var apiKey by remember { mutableStateOf("") }
    var selectedProvider by remember { mutableStateOf("OpenAI") }
    var showApiWarning by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalSpacing = 24.dp
        ) {
            // Title
            Text(
                text = "Settings",
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .scale(fadeTransition),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayMedium
            )

            // Dark mode toggle
            Box(
                modifier = Modifier
                    .fillMaxWidth(320.dp)
                    .padding(top = 8.dp)
                    .scale(fadeTransition)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Dark Mode",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Switch(
                        checked = darkMode,
                        onCheckedChange = { darkMode = it }
                    )
                }
            }

            // Notifications toggle
            Box(
                modifier = Modifier
                    .fillMaxWidth(320.dp)
                    .padding(top = 16.dp)
                    .scale(fadeTransition)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Notifications",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Switch(
                        checked = notifications,
                        onCheckedChange = { notifications = it }
                    )
                }
            }

            // API Configuration section
            if (showApiWarning) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(320.dp)
                        .padding(top = 16.dp)
                        .background(MaterialTheme.colorScheme.error.copy(alpha = 0.1f))
                        .clip(Clip.RectangleShape)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "⚠️ API key invalid or expired",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(
                            onClick = {},
                            modifier = Modifier.width(80.dp).height(24.dp)
                        ) {
                            Text(text = "Reset", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth(320.dp)
                    .padding(top = 24.dp)
                    .scale(fadeTransition)
            ) {
                outlinedTextField(
                    value = apiKey,
                    onValueChange = { apiKey = it },
                    label = { Text(text = "API Key") },
                    placeholder = { Text(text = "Enter API key") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    isPassword = true,
                    keyboardOptions = androidx.compose.ui.input.keyboard.KeyboardOptions(
                        keyboardType = androidx.compose.ui.input.keyboard.KeyboardType.Text
                    )
                )
            }

            // Provider selection
            Box(
                modifier = Modifier
                    .fillMaxWidth(320.dp)
                    .padding(top = 16.dp)
                    .scale(fadeTransition)
            ) {
                androidx.compose.material3.outlinedDropdownBox(
                    modifier = Modifier.fillMaxSize(),
                    expanded = false
                ) {
                    Text(
                        text = selectedProvider,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    androidx.compose.material3.DropdownMenuItem(
                        onClick = {},
                        text = "OpenAI"
                    )
                    androidx.compose.material3.DropdownMenuItem(
                        onClick = {},
                        text = "Anthropic"
                    )
                    androidx.compose.material3.DropdownMenuItem(
                        onClick = {},
                        text = "Google"
                    )
                }
            }

            // Action buttons
            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth(320.dp)
                    .padding(top = 24.dp)
                    .scale(fadeTransition)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.width(320.dp).height(56.dp)
                ) {
                    Text(text = "Save Changes", color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }
}