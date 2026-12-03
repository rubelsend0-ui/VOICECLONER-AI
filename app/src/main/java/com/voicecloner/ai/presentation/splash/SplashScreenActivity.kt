package com.voicecloner.ai.presentation.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen
import com.voicecloner.ai.presentation.onboarding.OnboardingActivity

class SplashScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "VoiceCloner AI",
                "Create and explore AI voices",
                listOf("Get Started" to {
                    startActivity(Intent(this, OnboardingActivity::class.java))
                })
            )
        }
    }
}
