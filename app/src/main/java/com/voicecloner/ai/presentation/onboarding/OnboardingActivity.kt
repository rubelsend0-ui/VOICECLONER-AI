package com.voicecloner.ai.presentation.onboarding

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
import androidx.compose.foundation.size.size
import androidx.compose.foundation.text.basic.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.fillParentMax
import androidx.compose.ui.layout.fillMaxWidth
import androidx.compose.ui.layout.fillMaxSize
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import com.voicecloner.ai.R

class OnboardingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnboardingScreen()
        }
    }
}

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    currentIndex: Int = 0,
    onNext: (() -> Unit)? = null
) {
    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Progress indicator
            Text(
                text = "0${currentIndex + 1}/3",
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .scale(fadeTransition),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )

            // Onboarding cards
            Box(modifier = Modifier.scale(fadeTransition)) {
                // Card 1: Recording
                Surface(
                    modifier = Modifier
                        .width(320.dp)
                        .height(200.dp)
                        .padding(16.dp)
                        .clip(Clip.RectangleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    elevation = 8.dp
                ) {
                    // Waveform visualization placeholder
                    // ... waveform code
                }

                // Card 2: Text-to-Speech
                Surface(
                    modifier = Modifier
                        .width(320.dp)
                        .height(200.dp)
                        .padding(16.dp)
                        .clip(Clip.RectangleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    elevation = 8.dp
                ) {
                    // TTS placeholder
                }

                // Card 3: Voice Cloning
                Surface(
                    modifier = Modifier
                        .width(320.dp)
                        .height(200.dp)
                        .padding(16.dp)
                        .clip(Clip.RectangleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    elevation = 8.dp
                ) {
                    // Voice cloning placeholder
                }
            }

            // Buttons
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(top = 32.dp)
                    .scale(fadeTransition)
            ) {
                Spacer(modifier = Modifier.weight(1f))
                if (currentIndex < 2) {
                    TextButton(
                        onClick = { /* navigate to next */ },
                        modifier = Modifier.width(200.dp).height(56.dp)
                    ) {
                        Text(text = "Next", color = MaterialTheme.colorScheme.onPrimary)
                    }
                } else {
                    TextButton(
                        onClick = { /* finish onboarding */ },
                        modifier = Modifier.width(200.dp).height(56.dp)
                    ) {
                        Text(text = "Get Started", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}