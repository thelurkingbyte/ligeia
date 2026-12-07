package com.ligeia.vox.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ligeia.vox.data.AudioTrack
import com.ligeia.vox.ui.theme.GothicColorScheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LibraryMusic

@Composable
fun LibraryScreen(
    onTrackSelected: (AudioTrack) -> Unit,
    padding: androidx.compose.foundation.layout.PaddingValues = androidx.compose.foundation.layout.PaddingValues(0.dp)
) {
    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = Modifier.fillMaxSize().padding(padding)
    ) {
        TopAppBar(
            title = { Text(text = "Library") },
            colors = androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors(
                containerColor = colorScheme.surface
            ),
        )

        Button(
            onClick = { /* SAF picker would be launched from parent */ },
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.secondary,
                contentColor = colorScheme.onSecondary
            ),
            icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = colorScheme.onSecondary) }
        ) {
            Text(text = "Add tracks")
        }

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tracks",
            style = MaterialTheme.typography.titleLarge,
            color = colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(items = listOf<AudioTrack>()) { track ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    shape = androidx.compose.material3.Shapes.Medium,
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = colorScheme.surface
                    ),
                    onClick = { onTrackSelected(track) }
                ) {
                    androidx.compose.foundation.layout.Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LibraryMusic,
                            contentDescription = "Track",
                            tint = colorScheme.onSurfaceVariant
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = track.title, style = MaterialTheme.typography.bodyMedium, color = colorScheme.onSurface)
                            track.artist?.let { artist ->
                                Text(text = artist, style = MaterialTheme.typography.bodySmall, color = colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}
