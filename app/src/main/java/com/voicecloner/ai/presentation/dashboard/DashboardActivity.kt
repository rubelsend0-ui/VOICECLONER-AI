package com.voicecloner.ai.presentation.dashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.FadeIn
import androidx.compose.foundation.Button
import androidx.compose.foundation.layout.align
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.rememberProportions
import androidx.compose.foundation.text.basic.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.outlinedNavigationBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.fillParentMax
import androidx.compose.ui.layout.fillMaxWidth
import androidx.compose.ui.layout.fillMaxSize
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import com.voicecloner.ai.R

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DashboardScreen()
        }
    }
}

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    onRecordingClick: (() -> Unit)? = null,
    onUploadClick: (() -> Unit)? = null,
    onVoiceCloningClick: (() -> Unit)? = null,
    onLibraryClick: (() -> Unit)? = null,
    onProfileClick: (() -> Unit)? = null
) {
    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App header
            Text(
                text = "VoiceCloner AI",
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .scale(fadeTransition),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayMedium
            )

            // Navigation bar
            outlinedNavigationBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(fadeTransition),
                defaultDestination = 1,
                onDestinationSelected = { destination ->
                    when (destination) {
                        0 -> onRecordingClick?.invoke()
                        1 -> onUploadClick?.invoke()
                        2 -> onVoiceCloningClick?.invoke()
                        3 -> onLibraryClick?.invoke()
                        4 -> onProfileClick?.invoke()
                    }
                }
            ) {
                NavigationBarItem(
                    icon = { Icon(
                        painter = painterResource(id = R.drawable.ic_record),
                        contentDescription = "Record"
                    ) },
                    label = { Text("Record") }
                )
                NavigationBarItem(
                    icon = { Icon(
                        painter = painterResource(id = R.drawable.ic_upload),
                        contentDescription = "Upload"
                    ) },
                    label = { Text("Upload") }
                )
                NavigationBarItem(
                    icon = { Icon(
                        painter = painterResource(id = R.drawable.ic_clone),
                        contentDescription = "Voice Cloning"
                    ) },
                    label = { Text("Clone") }
                )
                NavigationBarItem(
                    icon = { Icon(
                        painter = painterResource(id = R.drawable.ic_library),
                        contentDescription = "Library"
                    ) },
                    label = { Text("Library") }
                )
                NavigationBarItem(
                    icon = { Icon(
                        painter = painterResource(id = R.drawable.ic_profile),
                        contentDescription = "Profile"
                    ) },
                    label = { Text("Profile") }
                )
            }

            // Floating action button area
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}