# Repository Research Report — BitChord

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/kushagrasinghx/BitChord |
| Owner / Name | kushagrasinghx / BitChord |
| Default branch | `main` (inferred from README links) |
| Platform | Android (phone, Wear OS, TV), plus desktop targets |
| Language | Kotlin |
| Framework | Jetpack Compose, Compose Multiplatform, Media3 / ExoPlayer |
| Architecture | Multi-module: `:app`, `:shared`, `:sharedUi`, `:tv`, `:wearos`, `:web`, `:backend`, `:native` |
| Playback / media | YouTube Music streaming (via NewPipe Extractor / Innertube), local file playback, offline downloads, foreground media session service, gapless playback with crossfade, Hi-Res FLAC/ALAC, system equalizer, USB DAC bit-perfect output |
| Permissions | INTERNET, ACCESS_NETWORK_STATE, WAKE_LOCK, FOREGROUND_SERVICE, FOREGROUND_SERVICE_MEDIA_PLAYBACK, FOREGROUND_SERVICE_DATA_SYNC, POST_NOTIFICATIONS, VIBRATE, MODIFY_AUDIO_SETTINGS, BLUETOOTH_CONNECT, BLUETOOTH (<=30), REQUEST_INSTALL_PACKAGES, READ_MEDIA_AUDIO, READ_EXTERNAL_STORAGE (<=32), WRITE_EXTERNAL_STORAGE (<=28), READ_PHONE_STATE (removed via merger) |
| Integrations | Google sign-in, Spotify, Discord Rich Presence, Last.fm scrobbling, ListenBrainz scrobbling, Android Auto, Cast, home-screen widgets, Quick Settings tile, Wear OS companion |
| Notable dependencies | AGP 8.10.1, Kotlin 2.3.20, Compose 1.10.3, NewPipe Extractor (JitPack), Media3 ExoPlayer, Hilt/Dagger (inferred from DI usage), WorkManager |
| Maintenance status | Actively maintained; recent releases; AGP pinned at 8.10.1 with R8 override comment explaining a debug-mode dex bug |
| Setup constraints | Requires Android SDK; desktop targets build without SDK. `local.properties` or `ANDROID_HOME` needed for `:app`/`:tv`/`:wearos`. |
| License | **GPLv3** (copyleft). See LICENSE file. Trademark/brand not licensed under GPL. |

## Confirmed features (traced to code)

1. **YouTube Music streaming & search** — `:innertube`-style source (via NewPipe Extractor dependency declared in settings.gradle.kts jitpack repo; `data/` package under `com.music.bitchord`). Manifest hosts `music.youtube.com` path prefixes `/watch`, `/playlist`, `/browse`, `/channel`, `/search` (AndroidManifest.xml:200-212).
2. **Local music library integration** — Manifest audio file intent filters (`audio/*`, `application/ogg`, `application/x-ogg`, `application/x-flac`) answered by `MusicLink.LocalFile` (AndroidManifest.xml:269-278). `READ_MEDIA_AUDIO` + `READ_EXTERNAL_STORAGE` permissions.
3. **Offline downloads** — `DownloadService` foreground service with `dataSync` type (AndroidManifest.xml:656-659). WorkManager `SystemForegroundService` for recovery (AndroidManifest.xml:664-667).
4. **Background playback** — `PlaybackService` exported, `foregroundServiceType="mediaPlayback"`, implements `MediaLibraryService` + `MediaSessionService` + `MediaBrowserService` (AndroidManifest.xml:608-617).
5. **Gapless playback & crossfade** — advertised in README (Features → Playback). No specific file traced yet.
6. **Hi-Res lossless (FLAC/ALAC)** — README mentions configurable module source. `MODIFY_AUDIO_SETTINGS` + `android.hardware.usb.host` for USB DAC bit-perfect output (AndroidManifest.xml:21-22).
7. **System equalizer** — README lists "System equalizer integration".
8. **Playback speed 0.5×–2.0× & skip silence** — README lists both.
9. **Sleep timer** — README lists fixed presets or "stop after this track".
10. **Stats for nerds** (codec, bit depth, sample rate) — README lists on now-playing screen.
11. **Animated album canvas / motion artwork** — README lists "Animated album canvas".
12. **Word-synced lyrics** — README credits lrc.red, BiniLyrics, BetterLyrics, LyricsPlus, SimpMusic, Unison, Megalobiz, KuGou, LRCLIB, Genius.
13. **Dynamic artwork-driven theming** — README lists Material palette from album art.
14. **Frosted-glass UI (Haze)** — README lists Telegram-style translucent bars via Haze, Material 3 theming.
15. **Per-network audio quality** — Wi-Fi vs mobile data ceilings. `ACCESS_NETWORK_STATE` permission.
16. **Discord Rich Presence** — README lists live track/artist/album/progress.
17. **Scrobbling** — Last.fm and ListenBrainz.
18. **Pluggable module sources** — add/edit/test/health-check module sources.
19. **Google account sign-in** — personalized content.
20. **Spotify integration** — play playlists and Liked Songs.
21. **Home-screen widgets** — 2×2 square, 4×2 wide, 4×1 pill (MediaWidgetSquare/Wide/Pill, AndroidManifest.xml:699-734).
22. **Quick Settings tile** — `PlaybackTile` with `BIND_QUICK_SETTINGS_TILE` (AndroidManifest.xml:737-746).
23. **Media button receiver** — headset/Bluetooth controls (AndroidManifest.xml:644-650).
24. **Android Auto** — `com.google.android.gms.car.application` meta-data + `automotive_app_desc` (AndroidManifest.xml:115-117).
25. **Cast** — `CastOptionsProvider` meta-data (AndroidManifest.xml:779-781).
26. **YouTube Music link handling** — VIEW intent filters for music.youtube.com and youtu.be (AndroidManifest.xml:200-225).
27. **Share → app** — SEND text/plain filter (AndroidManifest.xml:256-260).
28. **Listen Together invites** — custom `bitchord` scheme + HTTPS app link autoVerify (AndroidManifest.xml:230-248).
29. **Multiple launcher icon aliases** — 20+ activity-aliases for alternate icons (AndroidManifest.xml:286-606).
30. **In-app updates** — `REQUEST_INSTALL_PACKAGES` + FileProvider for APK serving (AndroidManifest.xml:46, 768-776).

## Suspected / unverified features

- Automix (Beta) — DJ-style beat-matching transitions; README only, no code traced.
- Apple-like lyrics animation — README credits `binimum/am-lyrics`; no code traced.
- Bit-perfect USB exclusive output — README thanks `mornyeapp/Mornye`; manifest has USB host feature + `MODIFY_AUDIO_SETTINGS`.

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| Local file playback via SAF / MediaStore | Beginner | Manifest audio intent filters + `READ_MEDIA_AUDIO` are the pattern to follow. |
| Background playback via Media3 MediaSessionService | Intermediate | `PlaybackService` pattern; needed for any music app. |
| Offline downloads | Intermediate | `DownloadService` + WorkManager recovery pattern. |
| Home-screen widgets | Beginner–Intermediate | `MediaWidget*` receivers; good for Ligeia's gothic identity. |
| Quick Settings tile | Beginner | `PlaybackTile` pattern. |
| Media button / headset controls | Beginner | `MediaButtonReceiver` pattern. |
| Android Auto / Cast | Advanced | Requires Google services; optional/deferred. |
| Dynamic color theming from artwork | Intermediate | Material 3 palette extraction; fits gothic dark theme if restrained. |
| Word-synced lyrics | Intermediate | Multiple providers listed; adds network dependency. |

## License / attribution considerations for Ligeia

- **GPLv3 copyleft**: If Ligeia incorporates any BitChord source code, Ligeia must also be GPLv3 and provide Corresponding Source. This is a strong restriction for a teaching project that may want a more permissive license.
- **Ideas only**: Reimplementing features independently (local playback, background service, widgets, etc.) is fine — ideas are not copyrightable.
- **Assets**: Do not copy icons, artwork, or the BitChord name/logo. Check each asset's license individually.
