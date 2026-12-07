# Repository Research Report — ArchiveTune

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/rukamori/ArchiveTune |
| Owner / Name | rukamori / ArchiveTune |
| Default branch | `main` (also has `dev` branch referenced for early access) |
| Platform | Android (phone, TV, Automotive) |
| Language | Kotlin |
| Framework | Jetpack Compose, Material 3 Expressive, Media3 / ExoPlayer |
| Architecture | Multi-module: `:app`, `:core`, `:lyrics:*` (kugou, lrclib, simpmusic, paxsenix, betterlyrics, unison, youlyplus, lrcred, binimum, megalobiz), `:lastfm`, `:canvas`, `:shazamkit`, `:spotifycore`, `:morideobfuscator`, `:modules` |
| Playback / media | YouTube Music streaming, local file playback, Hi-Res audio modules, EBU R128 loudness normalization, bit-perfect DAC support, tempo/pitch/speed controls, crossfade, customizable equalizer + spatial audio, SponsorBlocks, Android Auto, background listening, ad-free playback |
| Permissions | INTERNET, POST_NOTIFICATIONS, ACCESS_NETWORK_STATE, READ_MEDIA_AUDIO, RECORD_AUDIO, MODIFY_AUDIO_SETTINGS, READ_EXTERNAL_STORAGE (<=32), RECEIVE_BOOT_COMPLETED, WAKE_LOCK, FOREGROUND_SERVICE, FOREGROUND_SERVICE_MICROPHONE, FOREGROUND_SERVICE_MEDIA_PLAYBACK, FOREGROUND_SERVICE_DATA_SYNC, BLUETOOTH (<=30), BLUETOOTH_CONNECT, VIBRATE, `android.hardware.usb.host` (not required) |
| Integrations | Multiple account support, Spotify playlist import, YouTube Music account, Last.fm/libre.fm/custom scrobbling, ListenBrainz sync, Discord Rich Presence, music recognition (ShazamKit), Android Auto, Google Cast, home-screen widgets (10+ widget types), Quick Settings tile (music recognition, AOD), backup/restore (online + offline), module packages (`.arch` provider packages) |
| Notable dependencies | AGP (version catalog via libs.plugins), Kotlin, Compose, NewPipe Extractor (optional local via includeBuild), Material Color Utilities, Metrolist (base framework inspiration), SimpMusic/BetterLyrics (lyrics), Read You & Seal (UI inspiration) |
| Maintenance status | Actively maintained; releases on GitHub, Obtainium, IzzyOnDroid; early access via Discord. Has `renovate.json` for dependency updates. |
| Setup constraints | Requires Android SDK. `local.properties` with `sdk.dir`. JitPack for NewPipe/TeamNewPipe dependencies. `org.gradle.caching=false`, `ksp.incremental=false` set. |
| License | **GPLv3** (copyleft). Name/logo/icon/branding NOT under GPLv3 — trademark separate. Unofficial forks must not present as official. |

## Confirmed features (traced to README + manifest)

1. **Multiple account support with quick switching** — README Features → Playback.
2. **Ad-free playback with background listening** — README.
3. **Sponsor blocks support** — README.
4. **Playlists, liked songs, subscriptions after sign-in** — README.
5. **Local file and local song playback** — README; manifest `audio/*` intent filters (ArchiveTune AndroidManifest.xml:178-188).
6. **Customizable player and notification interface** — README.
7. **Android Auto support** — README; manifest `CarArtworkProvider` + `com.google.android.gms.car.application` (ArchiveTune AndroidManifest.xml:243-247, plus automotive_app_desc inferred).
8. **Fast startup and lightweight performance** — README (claim, not traced to code).
9. **EBU R128 loudness normalization** — README Features → Audio.
10. **Bit-perfect and DAC support** — README; manifest `android.hardware.usb.host` + `MODIFY_AUDIO_SETTINGS` (AndroidManifest.xml:12, 28-30).
11. **Tempo, pitch, and playback speed controls** — README.
12. **Crossfade between tracks** — README.
13. **Customizable Equalizer, Equalizer system and spatial audio integration** — README; manifest `DISPLAY_AUDIO_EFFECT_CONTROL_PANEL` query (AndroidManifest.xml:32-35).
14. **Hi-res audio playback modules** — README; `MODULES.md` describes `.arch` provider package format.
15. **Live synced lyrics** — README Features → Lyrics & Discovery.
16. **Apple music lyrics feels** — README.
17. **Lyrics translation, AI Lyrics translation and romanization** — README.
18. **Music recognition for songs around you** — README; `RECORD_AUDIO` + `FOREGROUND_SERVICE_MICROPHONE` + `MusicRecognitionTileService` QS tile + `MusicRecognitionTileActionActivity` (AndroidManifest.xml:11, 19-20, 277-285).
19. **Listening statistics** — README.
20. **Import playlist from Spotify** — README Features → Sync & Social.
21. **Online and offline backup and restore** — README; `RestoreBackupFileActivity` with `application/octet-stream` filters (AndroidManifest.xml:215-231).
22. **YouTube Music account integration** — README.
23. **Last.fm, libre.fm and custom scrobbling** — README; `:lastfm` module.
24. **ListenBrainz history sync** — README.
25. **Customizable Discord Rich Presence** — README; `:discord` package + `DiscordOAuthCallbackActivity` (AndroidManifest.xml:478-490).
26. **Material 3 Expressive** — README Features → Interface; `Theme.ArchiveTune`.
27. **Multi customizable interface** — README.
28. **Album-art powered dynamic colors** — README; Material Color Utilities listed in acknowledgments.
29. **Up to 11 different player styles** — README.
30. **Up to 8 different player background styles** — README.
31. **Responsive layouts for different screen sizes** — README.
32. **Animated Artwork while playing** — README; `:canvas` module.
33. **Clean browsing, player, artist, album, lyrics views** — README; `ui/screens/` has AccountScreen, AlbumScreen, ArtistScreen, BrowseScreen, ChartsScreen, ExploreScreen, HistoryScreen, HomeScreen, LoginScreen, MoodAndGenresScreen, NewReleaseScreen, NewsScreen, Playlist screens, Podcast screens, search screens, settings screens, StatsScreen, YouTubeBrowseScreen.
34. **Deep playback and interface settings** — README Features → Customization; `ui/settings/`.
35. **Dynamic color theming options** — README.
36. **Gesture customization** — README.
37. **Animation and layout tuning** — README.
38. **Home-screen widgets (10+ types)** — README implies; manifest has MusicWidget, AlbumArtWidget, NowPlayingCardWidget, PlaybackDeckWidget, PlaybackCapsuleWidget, PlaybackCommandWidget, ListeningInsightsWidget, ArtworkNowPlayingWidget, MiniPlayerWidget, UpNextWidget, RecentlyPlayedWidget (AndroidManifest.xml:325-467).
39. **AOD (Always On Display) mode** — `AodModeTileService` QS tile + `AodDreamService` (AndroidManifest.xml:288-308).
40. **Module development / `.arch` provider packages** — README Module development; `:modules` module; `MODULES.md` authoring guide.
41. **App shortcuts** — `android.app.shortcuts` meta-data (AndroidManifest.xml:190-192).
42. **YouTube link handling** — VIEW intent filters for youtube.com, youtu.be, vnd.youtube schemes (AndroidManifest.xml:104-157).
43. **Share → app** — SEND text/plain and audio/* filters (AndroidManifest.xml:165-188).

## Suspected / unverified features

- "Ad-free playback" — depends on YouTube Music source; not independently verifiable from code alone.
- "Fast startup and lightweight performance" — subjective claim.
- AI Lyrics translation — requires external AI service; network dependency.

## License / attribution considerations for Ligeia

- **GPLv3 copyleft**: same restriction. Incorporating source requires Ligeia to be GPLv3.
- **Trademark**: ArchiveTune name, logo, icon, branding NOT under GPLv3. Do not reuse.
- **Acknowledgments**: Metrolist (base framework), SimpMusic/BetterLyrics (lyrics), Read You & Seal (UI inspiration) — these are cited as inspiration, not code sources.

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| Local file playback via MediaStore | Beginner | Manifest audio intent filters pattern. |
| Background playback via Media3 MediaSessionService | Intermediate | `MusicService` pattern. |
| Offline downloads | Intermediate | `ExoDownloadService` + PlatformScheduler pattern. |
| EBU R128 loudness normalization | Intermediate | Audio DSP; good for consistent volume. |
| Tempo/pitch/speed controls | Intermediate | ExoPlayer capability. |
| Crossfade | Intermediate | ExoPlayer/ConcatenatingAdaptiveMediaSource. |
| Equalizer | Intermediate | `DISPLAY_AUDIO_EFFECT_CONTROL_PANEL` + system equalizer. |
| Home-screen widgets (multiple styles) | Beginner–Intermediate | 10+ widget receiver pattern; good for gothic identity. |
| Quick Settings tile | Beginner | `BIND_QUICK_SETTINGS_TILE` pattern. |
| Music recognition (ShazamKit) | Advanced | Requires microphone + external API; network dependency. |
| Backup/restore (JSON) | Beginner | Local file export/import; fits privacy focus. |
| Multiple player styles/themes | Intermediate | UI customization; fits gothic design system. |
| Dynamic color from artwork | Intermediate | Material Color Utilities; adaptable to gothic palette. |
| Android Auto | Advanced | Requires Google services; optional/deferred. |
| `.arch` pluggable modules | Advanced | Plugin architecture; adds complexity. |
