package com.ligeia.vox.playback

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.PlaybackException
import androidx.media3.session.MediaSessionService
import androidx.media3.session.MediaSession
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.common.util.UnstableApi
import com.ligeia.vox.MainActivity
import com.ligeia.vox.data.AudioTrack

@UnstableApi
class PlaybackService : MediaSessionService() {

    private lateinit var player: ExoPlayer
    private lateinit var session: MediaSession
    private lateinit var audioFocus: AudioFocusManager

    private var queue: List<AudioTrack> = emptyList()
    private var currentIndex: Int = -1

    override fun onCreate() {
        super.onCreate()

        player = ExoPlayer.Builder(this).build()

        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {}
            override fun onPlaybackStateChanged(@PlaybackException playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    advanceToNext()
                }
            }
            override fun onPositionDiscontinuity(
                reason: Int,
                oldPositionMs: Long,
                oldPositionReason: Int
            ) {}
        })

        val callback = object : MediaSession.Callback() {
            override fun onPlay() {
                player.play()
            }
            override fun onPause() {
                player.pause()
            }
            override fun onSkipToNext() {
                advanceToNext()
            }
            override fun onSkipToPrevious() {
                if (currentIndex > 0) {
                    playIndex(currentIndex - 1)
                }
            }
            override fun onStop() {
                player.stop()
                stopForeground(true)
                stopSelf()
            }
        }

        session = MediaSession(this, callback)
        session.isActive = true

        audioFocus = AudioFocusManager(
            context = this,
            player = player,
            onPause = {},
            onResume = {}
        )
        audioFocus.start()

        createNotificationChannel()
        startForeground(1, buildNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        intent?.let {
            val action = it.action
            when (action) {
                "com.ligeia.vox.LOAD_QUEUE" -> {
                    // Queue data would be passed via extras; handled by caller
                }
                else -> {
                    val mediaUri = it.getData()
                    val trackTitle = it.getStringExtra("track_title")
                    val trackArtist = it.getStringExtra("track_artist")
                    mediaUri?.let { uri ->
                        val track = AudioTrack(
                            id = uri.toString(),
                            title = trackTitle ?: uri.lastPathSegment ?: "Unknown Track",
                            artist = trackArtist,
                            uri = uri
                        )
                        loadQueue(listOf(track), 0)
                    }
                }
            }
        }
        return super.onStartCommand(intent, flags, startId)
    }

    fun loadQueue(tracks: List<AudioTrack>, startIndex: Int) {
        queue = tracks
        currentIndex = startIndex
        playIndex(startIndex)
    }

    private fun playIndex(index: Int) {
        if (index < 0 || index >= queue.size) return
        currentIndex = index
        val track = queue[index]
        val mediaItem = MediaItem.fromUri(track.uri).buildUpon()
            .setMediaId(track.id)
            .setTitle(track.title)
            .setArtist(track.artist ?: "Unknown Artist")
            .build()
        player.setMediaItem(mediaItem, true)
        player.prepare()
        player.play()
        updateNotification()
    }

    private fun advanceToNext() {
        if (currentIndex + 1 < queue.size) {
            playIndex(currentIndex + 1)
        } else {
            player.stop()
            stopForeground(true)
            stopSelf()
        }
    }

    fun setPlaybackSpeed(speed: Float) {
        player.setPlaybackSpeed(speed.coerceIn(0.5f, 2.0f))
    }

    fun getPlaybackSpeed(): Float = player.playbackSpeed

    override fun onGetSession(controllerType: String): MediaSession? {
        return session
    }

    override fun onDestroy() {
        audioFocus.stop()
        player.release()
        session.release()
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = android.app.NotificationChannel(
                CHANNEL_ID,
                "Ligeia Playback",
                android.app.NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Ongoing music playback"
                enableLights(false)
                enableVibration(false)
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun updateNotification() {
        val current = queue.takeIf { it.isNotEmpty() && currentIndex in it.indices }
            ?.getOrNull(currentIndex)
        val title = current?.title ?: "Ligeia"
        val artist = current?.artist ?: ""

        val playIntent = Intent(this, MainActivity::class.java).apply {
            action = "com.ligeia.vox.PLAY"
        }
        val playPending = PendingIntent.getActivity(
            this, 0, playIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle(title)
            .setContentText(artist)
            .setContentIntent(playPending)
            .setOngoing(true)
            .setCategory(NotificationCompat.CATEGORY_TRANSPORT)
            .build()

        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
        manager.notify(1, notification)
    }

    private fun buildNotification(): Notification {
        val playIntent = Intent(this, MainActivity::class.java).apply {
            action = "com.ligeia.vox.PLAY"
        }
        val playPending = PendingIntent.getActivity(
            this, 0, playIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle("Ligeia")
            .setContentText("Playback active")
            .setContentIntent(playPending)
            .setOngoing(true)
            .setCategory(NotificationCompat.CATEGORY_TRANSPORT)
            .build()
    }

    companion object {
        const val CHANNEL_ID = "com.ligeia.vox.playback"
        const val ACTION_PLAYBACK_STATE_CHANGED = "com.ligeia.vox.PLAYBACK_STATE_CHANGED"
    }
}
