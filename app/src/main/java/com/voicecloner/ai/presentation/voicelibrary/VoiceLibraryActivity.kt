package com.voicecloner.ai.presentation.voicelibrary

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
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.unit.dp
import com.voicecloner.ai.R

class VoiceLibraryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceLibraryScreen()
        }
    }
}

@Composable
fun VoiceLibraryScreen(
    modifier: Modifier = Modifier,
    onFavoriteClick: ((String) -> Unit)? = null
) {
    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

    // Sample voice profiles
    val voiceProfiles = remember {
        mutableListOf(
            VoiceProfile(
                id = "voice_1",
                name = "Alex",
                description = "Professional male voice",
                isFavorite = true,
                waveformData = generateSampleWaveform()
            ),
            VoiceProfile(
                id = "voice_2",
                name = "Sarah",
                description = "Warm female voice",
                isFavorite = false,
                waveformData = generateSampleWaveform()
            ),
            VoiceProfile(
                id = "voice_3",
                name = "Michael",
                description = "Deep male voice",
                isFavorite = false,
                waveformData = generateSampleWaveform()
            ),
            VoiceProfile(
                id = "voice_4",
                name = "Emma",
                description = "Clear female voice",
                isFavorite = true,
                waveformData = generateSampleWaveform()
            )
        )
    }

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
            Text(
                text = "Voice Library",
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .scale(fadeTransition),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.displayMedium
            )

            // Voice cards grid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .scale(fadeTransition)
            ) {
                LazyColumn(
                    content = {
                        items(voiceProfiles) { profile ->
                            VoiceCard(
                                profile = profile,
                                onFavoriteToggle = { onFavoriteClick?.invoke(profile.id) },
                                onPlay = { /* play audio */ },
                                onDownload = { /* download audio */ }
                            )
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

data class VoiceProfile(
    val id: String,
    val name: String,
    val description: String,
    val isFavorite: Boolean,
    val waveformData: List<Float>
)

@Composable
fun VoiceCard(
    profile: VoiceProfile,
    onFavoriteToggle: (() -> Unit)?,
    onPlay: (() -> Unit)?,
    onDownload: (() -> Unit)?
) {
    val isFavorite = profile.isFavorite
    val favoriteTransition = rememberInfiniteTransition()

    Surface(
        modifier = Modifier
            .width(340.dp)
            .height(120.dp)
            .padding(8.dp)
            .clip(Clip.RectangleShape)
            .background(MaterialTheme.colorScheme.surface)
            .elevation(4.dp),
        elevation = if (profile.isFavorite) 8.dp else 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            // Waveform visualization
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .height(60.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clip(Clip.RectangleShape)
            ) {
                // Simple waveform bars
                val waveform = profile.waveformData
                if (waveform.isNotEmpty()) {
                    WaveformBars(waveform = waveform.take(20).map { it * 30 }.toList())
                }
            }

            // Voice info
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = profile.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = profile.description,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Favorite button
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .align(Alignment.End)
            ) {
                androidx.compose.material3.rememberCheckbox(
                    checked = isFavorite,
                    onCheckedChange = { onFavoriteToggle?.invoke() },
                    modifier = Modifier
                        .scale(favoriteTransition.animateFloatAsState(1f).value)
                )
            }

            // Play and Download buttons
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .align(Alignment.BottomEnd)
            ) {
                Button(
                    onClick = { onPlay?.invoke() },
                    modifier = Modifier.width(60.dp).height(36.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_play),
                        contentDescription = "Play"
                    )
                }

                if (onDownload != null) {
                    Button(
                        onClick = { onDownload.invoke() },
                        modifier = Modifier.width(60.dp).height(36.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_download),
                            contentDescription = "Download"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WaveformBars(
    modifier: Modifier = Modifier,
    waveform: List<Float>
) {
    Row(
        modifier = modifier
            .height(16.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spaceEvenly
    ) {
        items(waveform.size) { index ->
            val height = waveform[index].coerceIn(1f, 30f)
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(height.dp)
                    .background(MaterialTheme.colorScheme.primary)
                    .clip(Clip.RectangleShape)
            )
        }
    }
}