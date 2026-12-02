package com.voicecloner.ai.presentation.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.FadeIn
import androidx.compose.animation.rememberInfiniteTransition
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
import androidx.compose.runtime.Recomposable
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
import androidx.compose.ui.unit.dp
import com.voicecloner.ai.R

class SplashScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SplashScreen()
        }
    }
}

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    enterTransition: Float = 1f,
    exitTransition: Float = 0f
) {
    val transition = rememberInfiniteTransition()
    val alpha by transition.animateFloatAsState(
        "splash_alpha",
        enterFromState = 0f,
        targetState = enterTransition
    )

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = AlignmentCenter
        ) {
            // App Name with animation
            Text(
                text = "VoiceCloner AI",
                modifier = Modifier
                    .padding(bottom = 32.dp)
                    .scale(alpha)
                    .size(72.dp),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayLarge,
                fadeIn(
                    initialAlpha = 0f,
                    animationSpec = tween(800)
                )
            )

            // Subtitle
            Text(
                text = "Clone any voice with AI",
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .scale(if (alpha > 0.5f) 1f else 0.8f),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
                fadeIn(
                    initialAlpha = 0f,
                    animationSpec = tween(800).delay(300)
                )
            )

            // Start button with smooth transition
            Box(
                modifier = Modifier
                    .padding(top = 48.dp)
                    .scale(if (alpha > 0.8f) 1f else 0.9f)
                    .alpha(alpha)
            ) {
                TextButton(
                    onClick = { /* Navigate to onboarding */ },
                    modifier = Modifier.width(200.dp).height(56.dp)
                ) {
                    Text(
                        text = "Get Started",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}