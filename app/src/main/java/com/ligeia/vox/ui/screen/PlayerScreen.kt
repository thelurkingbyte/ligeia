package com.ligeia.vox.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.ligeia.vox.data.AudioTrack
import com.ligeia.vox.ui.theme.GothicColorScheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.lifecycle.viewmodel.compose.viewModel

private val SLEEP_PRESETS = listOf(5, 15, 30, 60)
private val SPEED_PRESETS = listOf(0.5f, 1.0f, 1.5f, 2.0f)

@Composable
fun PlayerScreen(
    padding: PaddingValues = PaddingValues(0.dp),
    onPickFiles: () -> Unit,
    viewModel: PlayerViewModel
) {
    val colorScheme = MaterialTheme.colorScheme
    val currentTrack by viewModel.currentTrack.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()
    val sleepMinutes by viewModel.sleepMinutes.collectAsState()
    val playbackSpeed by viewModel.playbackSpeed.collectAsState()
    val history by viewModel.history.collectAsState(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
    ) {
        TopAppBar(
            title = { Text(text = "Ligeia") },
            colors = androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors(
                containerColor = colorScheme.surface
            ),
        )

        // Now Playing area (placeholder artwork)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clipToBounds()
                .graphicsLayer {
                    rotationY = 8f
                    scaleX = 0.96f
                    scaleY = 0.96f
                },
            shape = androidx.compose.material3.Shapes.ExtraLarge,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clipToBounds()
                    .graphicsLayer {
                        rotationX = 3f
                        scaleX = 0.98f
                        scaleY = 0.98f
                    }
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF1A1A1C), Color(0xFF141416), Color(0xFF0E0E0F))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    currentTrack?.let { track ->
                        Text(
                            text = track.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = colorScheme.onSurface,
                        )
                        track.artist?.let { artist ->
                            Text(
                                text = artist,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colorScheme.onSurfaceVariant,
                            )
                        }
                    } ?: run {
                        Text(
                            text = "No track playing",
                            style = MaterialTheme.typography.titleLarge,
                            color = colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(24.dp))

        // Choose files button
        Button(
            onClick = onPickFiles,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.secondary,
                contentColor = colorScheme.onSecondary
            )
        ) {
            Text(text = "Choose audio file")
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(24.dp))

        // Transport controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {},
                modifier = Modifier.size(52.dp),
                enabled = false
            ) {
                Icon(
                    imageVector = Icons.Default.SkipPrevious,
                    contentDescription = "Previous",
                    tint = colorScheme.onSurfaceVariant,
                )
            }
            Button(
                onClick = {
                    if (isPlaying) viewModel.pause() else viewModel.play()
                },
                modifier = Modifier.size(64.dp),
                shape = androidx.compose.material3.Shapes.Circle,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = colorScheme.onPrimary,
                )
            }
            IconButton(
                onClick = {},
                modifier = Modifier.size(52.dp),
                enabled = false
            ) {
                Icon(
                    imageVector = Icons.Default.SkipNext,
                    contentDescription = "Next",
                    tint = colorScheme.onSurfaceVariant,
                )
            }
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(32.dp))

        // Playback speed
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Speed",
                style = MaterialTheme.typography.labelLarge,
                color = colorScheme.onSurfaceVariant,
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
            SPEED_PRESETS.forEach { speed ->
                Button(
                    onClick = { viewModel.setPlaybackSpeed(speed) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (playbackSpeed == speed) colorScheme.primary else Color.Transparent,
                        contentColor = if (playbackSpeed == speed) colorScheme.onPrimary else colorScheme.onSurface
                    )
                ) { Text("${speed}x") }
            }
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(24.dp))

        // Crossfade & equalizer toggles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { viewModel.toggleCrossfade() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.crossfadeEnabled.value) colorScheme.primary else Color.Transparent,
                    contentColor = if (viewModel.crossfadeEnabled.value) colorScheme.onPrimary else colorScheme.onSurface
                )
            ) {
                Text(
                    text = "Crossfade: ${if (viewModel.crossfadeEnabled.value) "On" else "Off"}",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
            Button(
                onClick = { viewModel.toggleEqualizer() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.equalizerEnabled.value) colorScheme.primary else Color.Transparent,
                    contentColor = if (viewModel.equalizerEnabled.value) colorScheme.onPrimary else colorScheme.onSurface
                )
            ) {
                Text(
                    text = "Equalizer: ${if (viewModel.equalizerEnabled.value) "On" else "Off"}",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(24.dp))

        // Sleep timer preset buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sleep timer",
                style = MaterialTheme.typography.labelLarge,
                color = colorScheme.onSurfaceVariant,
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { viewModel.setSleepMinutes(0) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (sleepMinutes == 0) colorScheme.primary else Color.Transparent,
                    contentColor = if (sleepMinutes == 0) colorScheme.onPrimary else colorScheme.onSurface
                )
            ) { Text("Off") }
            SLEEP_PRESETS.forEach { minutes ->
                Button(
                    onClick = { viewModel.setSleepMinutes(minutes) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (sleepMinutes == minutes) colorScheme.primary else Color.Transparent,
                        contentColor = if (sleepMinutes == minutes) colorScheme.onPrimary else colorScheme.onSurface
                    )
                ) { Text("${minutes}m") }
            }
            Text(
                text = if (sleepMinutes > 0) "stops after $sleepMinutes min" else "timer off",
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
            )
        }

        androidx.compose.foundation.layout.Spacer(modifier = height(32.dp))

        // Recent history from Room
        Text(
            text = "Recent plays",
            style = MaterialTheme.typography.labelLarge,
            color = colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(items = history) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "●", style = MaterialTheme.typography.labelLarge, color = colorScheme.primary)
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(text = item.trackTitle, style = MaterialTheme.typography.bodyMedium, color = colorScheme.onSurface)
                        item.artist?.let { artist ->
                            Text(text = artist, style = MaterialTheme.typography.bodySmall, color = colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
