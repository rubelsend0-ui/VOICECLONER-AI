package com.voicecloner.ai.presentation.recording

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.voicecloner.ai.presentation.VoiceClonerScreen

class RecordingStudioActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceClonerScreen(
                "Recording Studio",
                "Audio recording interface. Microphone recording functionality needs implementation.",
                listOf("Back to Dashboard" to { finish() })
            )
        }
    }
}
