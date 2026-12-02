package com.voicecloner.ai.presentation.profile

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
import com.voicecloner.ai.R

class UserProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UserProfileScreen()
        }
    }
}

@Composable
fun UserProfileScreen(
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition()
    val fadeTransition = remember { transition.animateFloatState(1f, initial = 0f) }

    // User profile data
    val userName = "Current User"
    val userEmail = "user@voicecloner.ai"
    val totalVoices = 12
    val favoriteCount = 5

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
            // Profile card
            Box(
                modifier = Modifier
                    .width(340.dp)
                    .height(200.dp)
                    .padding(24.dp)
                    .clip(Clip.RectangleShape)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                    .elevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.Start
                ) {
                    // Avatar placeholder
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(80.dp)
                            .background(MaterialTheme.colorScheme.primary)
                            .clip(Clip.Circle)
                    ) {
                        Text(
                            text = userName.substring(0, 1),
                            modifier = Modifier.align(Alignment.Center),
                            color = MaterialTheme.colorScheme.onPrimary,
                            style = MaterialTheme.typography.displayMedium
                        )
                    }

                    // User info
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = userName,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = userEmail,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Stats row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        _statItem(
                            icon = R.drawable.ic_star,
                            label = "$totalVoices\nVoices",
                            modifier = Modifier.scale(fadeTransition)
                        )
                        _statItem(
                            icon = R.drawable.ic.heart,
                            label = "$favoriteCount\nFavorites",
                            modifier = Modifier.scale(fadeTransition)
                        )
                        _statItem(
                            icon = R.drawable.ic.download,
                            label = "15\ngenerations",
                            modifier = Modifier.scale(fadeTransition)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Action buttons
            Box(
                modifier = Modifier
                    .fillMaxWidth(340.dp)
                    .padding(top = 16.dp)
                    .scale(fadeTransition)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.width(160.dp).height(48.dp)
                ) {
                    Text(text = "Manage Voices")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.width(160.dp).height(48.dp)
                ) {
                    Text(text = "Settings")
                }
            }
        }
    }
}

@Composable
fun _statItem(
    icon: Int,
    label: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(80.dp)
            .height(80.dp)
            .clip(Clip.RectangleShape)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = null
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            textAlign = androidx.compose.ui.Alignment.Center
        )
    }
}