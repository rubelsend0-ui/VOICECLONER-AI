package com.voicecloner.ai.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen
import com.voicecloner.ai.presentation.dashboard.DashboardActivity

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Login",
                "Authentication backend will be connected separately.",
                listOf("Continue" to {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                })
            )
        }
    }
}
