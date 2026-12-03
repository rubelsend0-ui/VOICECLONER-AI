package com.voicecloner.ai.presentation.voicelibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen

class VoiceLibraryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Voice Library",
                "Your saved voice profiles will appear here.",
                listOf("Back to Dashboard" to { finish() })
            )
        }
    }
}
