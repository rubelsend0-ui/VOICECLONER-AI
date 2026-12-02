package com.voicecloner.ai.presentation.voicecloning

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
import androidx.compose.material3.TextButton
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

class VoiceCloningActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceCloningScreen()
        }
    }
}

@Composable
fun VoiceCloningScreen(
    modifier: Modifier = Modifier,
    onGenerateClick: (() -> Unit)? = null
) {
    var textInput by remember { mutableStateOf("") }
    var selectedVoice by remember { mutableStateOf<String?>(null) }
    var isGenerating by remember { mutableStateOf(false) }

    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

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
                text = "Voice Cloning",
                modifier = Modifier
                    .scale(fadeTransition),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayMedium
            )

            // Text input
            outlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                label = { Text(text = "Text to Clone") },
                placeholder = { Text(text = "Enter text to generate speech") },
                modifier = Modifier
                    .fillMaxWidth(300.dp)
                    .height(80.dp),
                singleLine = false,
                keyboardOptions = androidx.compose.ui.input.keyboard.KeyboardOptions(
                    keyboardType = androidx.compose.ui.input.keyboard.KeyboardType.Text
                ),
                keyboardActions = androidx.compose.ui.input.keyboard.KeyboardActions(
                    onDone = { /* generate voice */ }
                )
            )

            // Voice selection
            Box(modifier = Modifier
                .fillMaxWidth(300.dp)
                .padding(top = 8.dp)) {
                Text(
                    text = selectedVoice != null
                        ? "Voice: ${selectedVoice}"
                        : "Select a voice",
                    modifier = Modifier.padding(bottom = 4.dp),
                    style = MaterialTheme.typography.bodySmall
                )

                Button(
                    onClick = { /* select voice */ },
                    modifier = Modifier.width(300.dp).height(48.dp)
                ) {
                    Text(text = "Select Voice", color = MaterialTheme.colorScheme.onPrimary)
                }
            }

            // Generate button
            if (!isGenerating) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(300.dp)
                        .padding(top = 16.dp)
                        .scale(fadeTransition)
                ) {
                    Button(
                        onClick = {
                            if (textInput.isNotEmpty() && selectedVoice != null) {
                                isGenerating = true
                                onGenerateClick?.invoke()
                            }
                        },
                        modifier = Modifier.width(300.dp).height(56.dp)
                    ) {
                        Text(text = "Generate Voice", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            } else {
                // Loading state
                Box(
                    modifier = Modifier
                        .fillMaxWidth(300.dp)
                        .padding(top = 16.dp)
                        .scale(fadeTransition)
                ) {
                    androidx.compose.material3.OutlinedTextButton(
                        onClick = {},
                        disabled = true
                    ) {
                        androidx.compose.material3.CircularProgressIndicator(
                            modifier = Modifier.size(24.dp)
                        )
                        Text(text = "Generating...", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}