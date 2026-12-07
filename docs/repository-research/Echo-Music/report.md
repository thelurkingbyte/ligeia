# Repository Research Report — Echo-Music (Android)

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/EchoMusicApp/Echo-Music |
| Owner / Name | EchoMusicApp / Echo-Music |
| Default branch | Not specified in README (assumed `main`) |
| Platform | Android (phone, TV, Automotive) |
| Language | Kotlin |
| Framework | Jetpack Compose, Material 3, Hilt/Dagger (inferred), Media3 / ExoPlayer, KSP, Protobuf, Spotless (ktfmt) |
| Architecture | Multi-module: `:app`, `:innertube`, `:paxsenixlyrics`, `:kugou`, `:betterlyrics`, `:lrclib`, `:simpmusic`, `:youlyplus`, `:shazamkit`, `:artistvideo`, `:canvas`, `:echomusiccanvas`, `:applecanvas`, `:unison`, `:core`, `:lyrics`, `:playback`, `:usbaudio`, `:metadata`, `:dsp-core`, `:audio-dsp`, `:domain` |
| Playback / media | YouTube Music streaming (ad-free), lossless/Hi-Res FLAC/ALAC up to 24-bit/192kHz (lossless-extension), 320 kbps (320kbs-extension), Data Saver Mode, background playback, offline downloads (download manager), crossfade, canvas animations, pause on mute, resume on Bluetooth, bit-perfect USB DAC passthrough, Bluetooth codec telemetry (LDAC, aptX HD) |
| Permissions | INTERNET, POST_NOTIFICATIONS, ACCESS_NETWORK_STATE, ACCESS_WIFI_STATE, CHANGE_WIFI_MULTICAST_STATE, ACCESS_COARSE_LOCATION, ACCESS_FINE_LOCATION, RECEIVE_BOOT_COMPLETED, WAKE_LOCK, FOREGROUND_SERVICE, FOREGROUND_SERVICE_MEDIA_PLAYBACK, FOREGROUND_SERVICE_DATA_SYNC, RECORD_AUDIO, FOREGROUND_SERVICE_MICROPHONE, READ_EXTERNAL_STORAGE, READ_MEDIA_AUDIO, WRITE_SETTINGS, BLUETOOTH_CONNECT, BLUETOOTH (<=30), BLUETOOTH_ADMIN (<=30), REQUEST_INSTALL_PACKAGES; features: microphone (not required), GPS (not required) |
| Integrations | Echo Connect (LAN sync/handoff with Echo Music Desktop), Odesli song sharing, set as ringtone, Google account (YouTube Music), Spotify, Last.fm, ListenBrainz, Discord Rich Presence, AI lyrics translation (API-Route, AI/ML API), music recognition (Echo Find via MusicRecognizer), Chromecast/Cast, Android Auto, home-screen widgets (10+ types), Quick Settings tile |
| Notable dependencies | AGP (version catalog), Kotlin, Compose, Hilt, KSP, Protobuf, NewPipe Extractor (optional via includeBuild), BravePipe Extractor (optional), Firebase (google-services, Crashlytics — optional), Media3 ExoPlayer, ShazamKit, MusicRecognizer library |
| Maintenance status | Actively maintained; releases on GitHub; in-app OTA updates removed (manual update via website); has `renovate.json` |
| Setup constraints | Requires Android SDK; `local.properties` with `sdk.dir`; Firebase `google-services.json` optional for analytics/crash reporting; build variant `assembleUniversalGmsDebug` |
| License | **GPL-3.0** (copyleft). README states "100% Free, Open-Source & Strictly Non-Commercial". |

## Confirmed features (traced to README + manifest)

1. **Ad-free YouTube Music streaming** — README Features → Streaming & Playback; acts as third-party client/parser.
2. **Lossless & Hi-Res Audio (FLAC/ALAC up to 24-bit/192kHz)** — via lossless-extension; bit-perfect DAC pass-through; Bluetooth LDAC/aptX HD telemetry; format badges (`FLAC`, `Hi-Res`, `Bit-Perfect`).
3. **320 kbps streaming** — via 320kbs-extension.
4. **Data Saver Mode** — reduce cellular data consumption.
5. **Seamless audio/video switching** — README.
6. **Background playback** — README; `MusicService` with `foregroundServiceType="mediaPlayback"` implements `MediaSessionService` + `MediaLibraryService` + `MediaBrowserService` (Echo-Music AndroidManifest.xml:485-496).
7. **Offline Mode / downloads** — download manager for tracks, albums, playlists; `ExoDownloadService` with `dataSync` type (AndroidManifest.xml:498-506).
8. **Crossfade** — smooth transitions between tracks.
9. **Canvas Animations** — visual animations while playing.
10. **Echo Find (music recognition)** — identify songs around you; `MusicRecognizer` library; `RECORD_AUDIO` + `FOREGROUND_SERVICE_MICROPHONE` + `RecognitionForegroundService` + `MusicRecognizerTileService` QS tile (AndroidManifest.xml:17-18, 770-790).
11. **Echo Brain** — on-device engine analyzing listening momentum, auto-injects tracks into queue.
12. **Smart Recommendations** — based on listening history.
13. **Comprehensive Browsing** — Charts, Podcasts, Moods, Genres.
14. **Multiple Lyric Animations** — word-by-word, Lyrics+ provider.
15. **AI Translation** — Google Translate integration; API-Route and AI/ML API support with API keys.
16. **Music Sharing via Odesli** — Song.link cross-platform sharing.
17. **Set as Ringtone** — direct ringtone setting.
18. **Pause on Mute** — auto-pause when device muted.
19. **Resume on Bluetooth** — playback resumes when headphones reconnect.
20. **UI Density Scale** — adjustable interface spacing.
21. **High Refresh Rate Support** — smoother UI on supported displays.
22. **Fluid UI & Animations** — Material 3 Emphasized easing, GPU-accelerated lyrics.
23. **Hide Player Thumbnail / Crop Album Art / Hide Video Songs / Hide YouTube Shorts** — UI customization options.
24. **Echo Connect** — 6-digit device pairing, auto Google login, bidirectional playlist sync, podcast progress sync, 5-min auto-sync + force sync, playback handoff & remote control (README Echo Connect section; `docs/ECHO_CONNECT.md`).
25. **320 kbps Audio Extension** — custom extension server endpoint; `Prefer Extension Audio` toggle.
26. **Lossless Audio Extension** — custom lossless server; bit-perfect pipeline; USB DAC OTG; Hi-Res Bluetooth.
27. **Home-screen widgets (10+ types)** — MusicWidget, TurntableWidget, PlaylistWidget, EchoModernWidget, EchoSquareWidget, EchoShowcaseWidget, EchoSlimWidget, EchoVinylWidget, EchoVintageWidget, EchoAdaptiveWidget + `AdaptiveQueueWidgetService` (AndroidManifest.xml:541-728).
28. **Quick Settings tile** — `MusicRecognizerTileService` (AndroidManifest.xml:781-790).
29. **Media button receiver** — `EchoMediaButtonReceiver` (AndroidManifest.xml:529-534).
30. **Cast** — `CastOptionsProvider` + `ReconnectionService` (AndroidManifest.xml:575-582).
31. **Android Auto** — `com.google.android.gms.car.application` meta-data + `automotive_app_desc` (AndroidManifest.xml:537-538).
32. **YouTube link handling** — extensive VIEW intent filters for youtube.com/youtu.be with autoVerify (AndroidManifest.xml:158-211).
33. **Listen Together invites** — HTTPS app link autoVerify + custom `echomusic` scheme (AndroidManifest.xml:122-142).
34. **Share links** — `share.echomusic.fun` autoVerify (AndroidManifest.xml:145-155).
35. **Share → app** — SEND text/plain filter (AndroidManifest.xml:214-220).
36. **Multiple launcher icon aliases** — 15+ activity-aliases for alternate icons (AndroidManifest.xml:227-445).
37. **Music DNA** — Genius track annotations with Wikipedia fallback.
38. **Crash activity** — separate `:crash` process (AndroidManifest.xml:89-93).

## Suspected / unverified features

- "Ad-free" — depends on YouTube Music source parsing; not independently verifiable.
- AI Translation quality — depends on external API key and service.
- Echo Brain recommendation quality — on-device claim, not traced to specific algorithm code.

## License / attribution considerations for Ligeia

- **GPL-3.0 copyleft**: same restriction. Incorporating source requires Ligeia to be GPL-3.0.
- **Acknowledgments**: Metrolist (architecture reference), Vivi Music (Spotify auth), ArchiveTune (Material You UI inspiration), Better Lyrics, SimpMusic, Music Recognizer (Echo Find), BravePipe (decryption/backup engine).
- **Firebase** is optional (analytics/crash reporting) — Ligeia should default to no analytics per AGENTS.md §10.

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| Local file playback | Beginner | Manifest audio intent filters pattern. |
| Background playback via Media3 | Intermediate | `MusicService` pattern. |
| Offline downloads | Intermediate | `ExoDownloadService` + WorkManager pattern. |
| Crossfade | Intermediate | ExoPlayer capability. |
| Pause on mute / resume on Bluetooth | Beginner | Audio focus / Bluetooth connect listeners. |
| Home-screen widgets (multiple styles) | Beginner–Intermediate | 10+ widget receiver pattern; fits gothic identity. |
| Quick Settings tile | Beginner | `BIND_QUICK_SETTINGS_TILE` pattern. |
| Media button / headset controls | Beginner | `MediaButtonReceiver` pattern. |
| Multiple launcher icon alternates | Beginner | Activity-alias pattern; fits gothic visual identity. |
| AI lyrics translation | Advanced | Requires external API + API key; network dependency; avoid per AGENTS.md §10 default. |
| Music recognition | Advanced | Microphone + external API; network dependency. |
| Echo Connect LAN sync | Advanced | mDNS + local HTTP; adds complexity; optional/deferred. |
| Extension sources (320kbps/lossless) | Advanced | Pluggable audio sources; network dependency. |
| Dynamic theming (Material You) | Intermediate | Material 3 color extraction; adapt to gothic palette. |
