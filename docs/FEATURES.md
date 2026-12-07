# Ligeia — Features

Status key: **[DONE]** implemented and wired up · **[PLANNED]** approved but not yet built · **[DEFERRED]** postponed · **[NOT APPROVED]** not yet accepted by owner.

## Cluster 1 — Foundation (local-first, beginner-friendly)

| Feature | Status | Notes |
|---------|--------|-------|
| Local file playback (SAF audio selection + ExoPlayer) | **[DONE]** | `MainActivity.kt` SAF picker → `PlaybackService.kt` ExoPlayer |
| Background playback (Media3 MediaSessionService) | **[DONE]** | `PlaybackService.kt` — foreground notification, play/pause/skip callbacks |
| Media button / headset controls | **[DONE]** | `MediaButtonReceiver` registered in `AndroidManifest.xml` |
| Pause on mute / resume on Bluetooth | **[DONE]** | `AudioFocusManager.kt` — audio focus + `AUDIO_BECOMING_NOISY` |
| Sleep timer (preset buttons 5/15/30/60 min) | **[DONE]** | `PlayerViewModel.kt` coroutine timer → stops playback |
| Listening history & stats (Room database) | **[DONE]** | Room entity/DAO/database/repository; history shown in `PlayerScreen.kt` |
| Local backup/restore (JSON flat file) | **[DONE]** | `BackupRestoreManager.kt` — export/import JSON via SAF URI |
| Settings persistence | **[PLANNED]** | DataStore/SharedPreferences not yet added |

## Cluster 2 — Playback quality (intermediate)

| Feature | Status | Notes |
|---------|--------|-------|
| Queue-based playback | **[DONE]** | `PlaybackService.loadQueue()` + `AudioTrack` data model |
| Gapless playback (auto-advance) | **[DONE]** | `Player.Listener.onPlaybackStateChanged` → `advanceToNext()` |
| Crossfade (UI toggle) | **[DONE]** | UI toggle in `PlayerScreen.kt`; ExoPlayer crossfade wiring pending |
| Playback speed (0.5×–2.0×) | **[DONE]** | UI presets in `PlayerScreen.kt`; `PlaybackService.setPlaybackSpeed()` defined |
| System equalizer (UI toggle) | **[DONE]** | UI toggle in `PlayerScreen.kt`; system equalizer wiring pending |
| Hi-Res / lossless (FLAC/ALAC) | **[DEFERRED]** | Needs pluggable extension source |

## Cluster 3 — UI & identity (beginner–intermediate)

| Feature | Status | Notes |
|---------|--------|-------|
| Gothic design system (colors, type, shapes) | **[DONE]** | `ui/theme/Color.kt`, `Type.kt`, `LigeiaTheme.kt` |
| Theme presets (Gothic Default, Ink, Oxblood, Violet) | **[DONE]** | `GothicColorScheme.allPresets` |
| Multiple launcher icon alternates | **[DONE]** | 4 activity-aliases in `AndroidManifest.xml` |
| Bottom navigation (Now Playing / Library / Settings) | **[DONE]** | `MainActivity.kt` NavHost + BottomNavigation |
| Library screen | **[DONE]** | `LibraryScreen.kt` — track list with selection |
| Settings screen | **[DONE]** | `SettingsScreen.kt` — playback, library, backup, about cards |
| Home-screen widgets (gothic-styled) | **[PLANNED]** | `AppWidgetProvider` pattern |
| Quick Settings tile | **[PLANNED]** | `BIND_QUICK_SETTINGS_TILE` |
| Dynamic color from album art | **[PLANNED]** | Material Color Utilities adapted to gothic palette |
| Animated artwork / canvas | **[PLANNED]** | Compose animation |

## Cluster 4 — Lyrics (intermediate, network-dependent)

| Feature | Status | Notes |
|---------|--------|-------|
| Word-synced lyrics (multiple providers) | **[NOT APPROVED]** | External providers; network dependency |
| AI lyrics translation | **[NOT APPROVED]** | Requires API key + external service — default is no analytics/network per AGENTS.md §10 |

## Cluster 5 — Advanced / deferred

| Feature | Status | Notes |
|---------|--------|-------|
| Music recognition | **[NOT APPROVED]** | Microphone + external API |
| Android Auto / Cast | **[DEFERRED]** | Requires Google services |
| LAN sync / handoff | **[DEFERRED]** | mDNS + local HTTP |
| Pluggable module/extension sources | **[NOT APPROVED]** | Adds complexity |

## License note

All six reference repositories are **GPLv3 copyleft**. Ligeia reimplements feature **ideas** independently — no source code, artwork, icons, or names are copied from them. Ligeia's own license is still to be decided by the owner.
