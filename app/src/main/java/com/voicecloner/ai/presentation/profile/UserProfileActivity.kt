package com.voicecloner.ai.presentation.profile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen
import com.voicecloner.ai.presentation.settings.SettingsActivity

class UserProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "My Profile",
                "Manage your account and voice projects.",
                listOf(
                    "Settings" to { startActivity(Intent(this, SettingsActivity::class.java)) },
                    "Back to Dashboard" to { finish() }
                )
            )
        }
    }
}
