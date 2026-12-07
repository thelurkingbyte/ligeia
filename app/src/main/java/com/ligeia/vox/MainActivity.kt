package com.ligeia.vox

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts.OpenDocument
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.navigation.BottomNavigationItem
import androidx.compose.material3.navigation.NavHost
import androidx.compose.material3.navigation.NavHostController
import androidx.compose.material3.navigation.rememberNavController
import androidx.compose.material3.navigation.currentBackStackEntryAsState
import androidx.compose.material3.materialicons.filled.Home
import androidx.compose.material3.materialicons.filled.LibraryMusic
import androidx.compose.material3.materialicons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ligeia.vox.data.AudioTrack
import com.ligeia.vox.ui.screen.LibraryScreen
import com.ligeia.vox.ui.screen.PlayerScreen
import com.ligeia.vox.ui.screen.PlayerViewModel
import com.ligeia.vox.ui.screen.SettingsScreen

class MainActivity : ComponentActivity() {

    private val playerViewModel: PlayerViewModel by viewModels()

    // Storage Access Framework launcher for picking audio files
    private val pickAudioFile: ActivityResultLauncher<String> =
        registerForActivityResult(OpenDocument()) { uri: Uri? ->
            uri?.let { selectedUri ->
                val track = AudioTrack(
                    id = selectedUri.toString(),
                    title = selectedUri.lastPathSegment ?: "Unknown Track",
                    artist = null,
                    uri = selectedUri
                )
                playerViewModel.selectTrack(track)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LigeiaTheme {
                LigeiaAppNav(
                    onPickFiles = { pickAudioFile.launch("audio/*") },
                    viewModel = playerViewModel
                )
            }
        }
    }
}

private const val ROUTE_NOW_PLAYING = "now_playing"
private const val ROUTE_LIBRARY = "library"
private const val ROUTE_SETTINGS = "settings"

@Composable
fun LigeiaAppNav(
    onPickFiles: () -> Unit,
    viewModel: PlayerViewModel
) {
    val navController = rememberNavController()
    val currentRoute by navController.currentBackStackEntryAsState()?.route?.state { ROUTE_NOW_PLAYING }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            androidx.compose.material3.navigation.BottomNavigation(
                backgroundColor = androidx.compose.material3.MaterialTheme.colorScheme.surface
            ) {
                BottomNavigationItem(
                    icon = { Icon(imageVector = Home, contentDescription = "Now Playing") },
                    label = { Text(text = "Now Playing") },
                    selected = currentRoute == ROUTE_NOW_PLAYING,
                    onClick = { navController.navigate(ROUTE_NOW_PLAYING) {
                        popBackStackToRoute(ROUTE_NOW_PLAYING)
                        launchSingleTop = true
                    } }
                )
                BottomNavigationItem(
                    icon = { Icon(imageVector = LibraryMusic, contentDescription = "Library") },
                    label = { Text(text = "Library") },
                    selected = currentRoute == ROUTE_LIBRARY,
                    onClick = { navController.navigate(ROUTE_LIBRARY) {
                        popBackStackToRoute(ROUTE_LIBRARY)
                        launchSingleTop = true
                    } }
                )
                BottomNavigationItem(
                    icon = { Icon(imageVector = Settings, contentDescription = "Settings") },
                    label = { Text(text = "Settings") },
                    selected = currentRoute == ROUTE_SETTINGS,
                    onClick = { navController.navigate(ROUTE_SETTINGS) {
                        popBackStackToRoute(ROUTE_SETTINGS)
                        launchSingleTop = true
                    } }
                )
            }
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = ROUTE_NOW_PLAYING) {
            composable(ROUTE_NOW_PLAYING) {
                PlayerScreen(
                    padding = innerPadding,
                    onPickFiles = onPickFiles,
                    viewModel = viewModel
                )
            }
            composable(ROUTE_LIBRARY) {
                LibraryScreen(
                    onTrackSelected = { track ->
                        viewModel.selectTrack(track)
                        navController.navigate(ROUTE_NOW_PLAYING)
                    },
                    padding = innerPadding
                )
            }
            composable(ROUTE_SETTINGS) {
                SettingsScreen(padding = innerPadding)
            }
        }
    }
}
