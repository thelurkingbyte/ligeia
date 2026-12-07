package com.ligeia.vox.ui.screen

import android.app.Application
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.ligeia.vox.data.AudioTrack
import com.ligeia.vox.data.room.HistoryRepository
import com.ligeia.vox.data.room.ListeningHistory
import com.ligeia.vox.playback.PlaybackService
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.isActive

class PlayerViewModel(application: Application) : AndroidViewModel(application) {

    private val historyRepository = ((application as com.ligeia.vox.LigeiaApp).historyRepository)

    private val _currentTrack = MutableLiveData<AudioTrack?>(null)
    val currentTrack: androidx.lifecycle.LiveData<AudioTrack?> = _currentTrack

    private val _isPlaying = MutableLiveData(false)
    val isPlaying: androidx.lifecycle.LiveData<Boolean> = _isPlaying

    private val _sleepMinutes = MutableLiveData(0)
    val sleepMinutes: androidx.lifecycle.LiveData<Int> = _sleepMinutes

    private val _playbackSpeed = MutableLiveData(1.0f)
    val playbackSpeed: androidx.lifecycle.LiveData<Float> = _playbackSpeed

    private val _crossfadeEnabled = MutableLiveData(false)
    val crossfadeEnabled: androidx.lifecycle.LiveData<Boolean> = _crossfadeEnabled

    private val _equalizerEnabled = MutableLiveData(false)
    val equalizerEnabled: androidx.lifecycle.LiveData<Boolean> = _equalizerEnabled

    val history: androidx.lifecycle.LiveData<List<ListeningHistory>> =
        historyRepository.getHistory().asLiveData()

    private var sleepJob: kotlinx.coroutines.Job? = null

    fun selectTrack(track: AudioTrack) {
        _currentTrack.value = track
        _isPlaying.value = true

        val intent = Intent(application, PlaybackService::class.java).apply {
            data = track.uri
            putExtra("track_title", track.title)
            putExtra("track_artist", track.artist)
        }
        application.startForegroundService(intent)

        viewModelScope.launch {
            historyRepository.addPlayedTrack(
                title = track.title,
                artist = track.artist,
                album = track.album,
                filePath = track.uri.toString(),
                durationMs = track.durationMs
            )
        }
    }

    fun loadQueue(tracks: List<AudioTrack>, startIndex: Int) {
        if (tracks.isEmpty()) return
        _currentTrack.value = tracks[startIndex]
        _isPlaying.value = true

        // Start service with first track; service handles queue advancement internally
        val track = tracks[startIndex]
        val intent = Intent(application, PlaybackService::class.java).apply {
            action = "com.ligeia.vox.LOAD_QUEUE"
            data = track.uri
            putExtra("track_title", track.title)
            putExtra("track_artist", track.artist)
            putExtra("queue_size", tracks.size)
            putExtra("start_index", startIndex)
        }
        application.startForegroundService(intent)
    }

    fun pause() {
        _isPlaying.value = false
    }

    fun play() {
        _isPlaying.value = true
    }

    fun setPlaybackSpeed(speed: Float) {
        _playbackSpeed.value = speed.coerceIn(0.5f, 2.0f)
    }

    fun toggleCrossfade() {
        _crossfadeEnabled.value = !(_crossfadeEnabled.value ?: false)
    }

    fun toggleEqualizer() {
        _equalizerEnabled.value = !(_equalizerEnabled.value ?: false)
    }

    fun setSleepMinutes(minutes: Int) {
        stopSleepTimer()
        _sleepMinutes.value = minutes
        if (minutes > 0) {
            startSleepTimer(minutes)
        }
    }

    private fun startSleepTimer(minutes: Int) {
        val millis = minutes.toLong() * 60 * 1000
        sleepJob = viewModelScope.launch {
            delay(millis)
            if (isActive) {
                _sleepMinutes.value = 0
                _isPlaying.value = false
                val intent = Intent(application, PlaybackService::class.java)
                application.stopService(intent)
            }
        }
    }

    private fun stopSleepTimer() {
        sleepJob?.cancel()
        sleepJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopSleepTimer()
    }
}
