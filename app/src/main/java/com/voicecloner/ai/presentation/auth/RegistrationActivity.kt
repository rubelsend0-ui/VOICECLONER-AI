package com.voicecloner.ai.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen

class RegistrationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Create Account",
                "Registration screen. Connect your authentication backend to enable accounts.",
                listOf("Back to Login" to {
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                })
            )
        }
    }
}
