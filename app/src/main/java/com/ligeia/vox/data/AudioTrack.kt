package com.ligeia.vox.data

import android.net.Uri

data class AudioTrack(
    val id: String,
    val title: String,
    val artist: String? = null,
    val album: String? = null,
    val uri: Uri,
    val durationMs: Long = 0,
    val size: Long = 0
)

data class PlaybackQueue(
    val tracks: List<AudioTrack>,
    val currentIndex: Int
)
