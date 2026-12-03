package com.voicecloner.ai.presentation.voicecloning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen

class VoiceCloningActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Voice Cloning",
                "Connect a voice generation API to enable voice synthesis.",
                listOf("Back to Dashboard" to { finish() })
            )
        }
    }
}
