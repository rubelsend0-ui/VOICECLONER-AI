package com.voicecloner.ai.presentation.onboarding

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen
import com.voicecloner.ai.presentation.auth.LoginActivity
import com.voicecloner.ai.presentation.auth.RegistrationActivity

class OnboardingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Welcome",
                "Record audio, explore voices and create voice projects.",
                listOf(
                    "Login" to { startActivity(Intent(this, LoginActivity::class.java)) },
                    "Create Account" to { startActivity(Intent(this, RegistrationActivity::class.java)) }
                )
            )
        }
    }
}
