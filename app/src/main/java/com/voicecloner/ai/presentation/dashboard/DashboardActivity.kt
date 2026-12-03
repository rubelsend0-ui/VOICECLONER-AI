package com.voicecloner.ai.presentation.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen
import com.voicecloner.ai.presentation.recording.RecordingStudioActivity
import com.voicecloner.ai.presentation.voicecloning.VoiceCloningActivity
import com.voicecloner.ai.presentation.voicelibrary.VoiceLibraryActivity
import com.voicecloner.ai.presentation.profile.UserProfileActivity
import com.voicecloner.ai.presentation.settings.SettingsActivity

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "VoiceCloner AI",
                "Your voice creation dashboard",
                listOf(
                    "Recording Studio" to { startActivity(Intent(this, RecordingStudioActivity::class.java)) },
                    "Voice Cloning" to { startActivity(Intent(this, VoiceCloningActivity::class.java)) },
                    "Voice Library" to { startActivity(Intent(this, VoiceLibraryActivity::class.java)) },
                    "My Profile" to { startActivity(Intent(this, UserProfileActivity::class.java)) },
                    "Settings" to { startActivity(Intent(this, SettingsActivity::class.java)) }
                )
            )
        }
    }
}
