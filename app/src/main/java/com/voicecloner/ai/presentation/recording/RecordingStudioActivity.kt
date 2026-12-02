package com.voicecloner.ai.presentation.recording

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.requestPermissions
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.NonNull
import androidx.compose.animation.FadeIn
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
import androidx.compose.material3.outlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.voicecloner.ai.R

class RecordingStudioActivity : ComponentActivity() {
    private val REQUEST_CODE_RECORD_AUDIO = 1001
    private val REQUEST_CODE_READ_STORAGE = 1002

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecordingStudioScreen()
        }
    }

    @Composable
    fun RecordingStudioScreen(
        modifier: Modifier = Modifier,
        onRecord: (() -> Unit)? = null,
        onUpload: (() -> Unit)? = null
    ) {
        var recordingPermission by remember { mutableStateOf(false) }
        var storagePermission by remember { mutableStateOf(false) }

        // Check permissions
        val recordAudioPermission = ContextCompat.checkSelfPermission(
            LocalContext.current,
            Manifest.permission.RECORD_AUDIO
        )
        val writeStoragePermission = ContextCompat.checkSelfPermission(
            LocalContext.current,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        )

        if (recordAudioPermission != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(
                arrayOf(Manifest.permission.RECORD_AUDIO),
                REQUEST_CODE_RECORD_AUDIO
            )
        }

        if (writeStoragePermission != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(
                arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                REQUEST_CODE_READ_STORAGE
            )
        }

        val transition = rememberInfiniteTransition()
        val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalSpacing = 24.dp
            ) {
                // Title
                Text(
                    text = "Recording Studio",
                    modifier = Modifier
                        .scale(fadeTransition),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.displayMedium
                )

                // Audio waveform visualization area
                Box(
                    modifier = Modifier
                        .width(350.dp)
                        .height(200.dp)
                        .padding(16.dp)
                        .clip(Clip.RectangleShape)
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)),
                    contentAlignment = Alignment.Center
                ) {
                    // Waveform placeholder
                    Text(
                        text = "Audio Waveform\nRecording Area",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = androidx.compose.ui.Alignment.HorizontalCenter
                    )
                }

                // Record button
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 40.dp)
                        .scale(fadeTransition)
                ) {
                    if (recordingPermission) {
                        Button(
                            onClick = {
                                // Start recording
                            },
                            modifier = Modifier.width(200.dp).height(56.dp)
                        ) {
                            Text(text = "Recording...", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    } else {
                        Button(
                            onClick = {
                                // Request permission and start
                                onRecord?.invoke()
                            },
                            modifier = Modifier.width(200.dp).height(56.dp)
                        ) {
                            Text(text = "Record", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }

                // Upload button
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(bottom = 40.dp, end = 24.dp)
                        .scale(fadeTransition)
                ) {
                    Button(
                        onClick = {
                            onUpload?.invoke()
                        },
                        modifier = Modifier.width(200.dp).height(56.dp)
                    ) {
                        Text(text = "Upload", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }

                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}