# Repository Research Report — BitChord Desktop Revived

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/Bntagaaa/BitChord-Desktop-Revived |
| Owner / Name | Bntagaaa / BitChord-Desktop-Revived |
| Default branch | `main` |
| Platform | Desktop (Windows, Linux); companion Android app is separate (`BitChord-Android-Connect`) |
| Language | Kotlin |
| Framework | Compose Multiplatform (desktop), Gradle |
| Architecture | Multi-module: `:desktopApp`, `:desktopRuntime`, `:desktopUi`, `:app`, `:shared`, `:sharedUi`, `:backend`, `:native`, `:packaging` |
| Playback / media | YouTube Music streaming, lossless/Hi-Res FLAC/ALAC, gapless playback & crossfade, Next-Generation AutoMix (AI beat/vocal analysis), Music Videos, offline downloads, local music library, equalizer, customizable audio output |
| Permissions | N/A (desktop app; no Android manifest) |
| Integrations | Cross Control (remote control/transfer between desktop and Android via BitChord Android Connect), secure device pairing (PIN/QR), Google Drive Backup & Restore, local backup/restore (JSON), Google account, Spotify, Discord Rich Presence, ListenBrainz scrobbling, extensible module sources |
| Notable dependencies | Compose Multiplatform, Java 21 (build requirement), Gradle |
| Maintenance status | Community-maintained fork; active releases; continues original BitChord desktop |
| Setup constraints | Java 21 and Git. `./gradlew :desktopApp:run` (Linux) or `.\gradlew.bat :desktopApp:run` (Windows). |
| License | **GPLv3** (copyleft). Builds on original BitChord GPL code. Third-party assets may have separate licenses. |

## Confirmed features (traced to README)

1. **YouTube Music streaming** — search, browse, play (README: Playback & Audio).
2. **Lossless & Hi-Res audio** — FLAC/ALAC from module sources (README).
3. **Gapless playback & Crossfade** — seamless transitions (README).
4. **Next-Generation AutoMix** — AI-assisted beat and vocal analysis for transitions (README).
5. **Music Videos** — switch between audio and video playback (README).
6. **Offline downloads** — individual tracks and playlists (README).
7. **Local music library** — play and organize device-stored music (README).
8. **Best Part** — jump to most replayed section of a song (README).
9. **Advanced audio controls** — equalizer, playback settings, customizable audio output (README).
10. **Cross Control** — remotely control and transfer playback between desktop and Android (README; references BitChord Android Connect).
11. **Secure device pairing** — encrypted communication, automatic discovery, PIN and QR pairing (README).
12. **Google Drive Backup & Restore** — sync listening history, stats, Replay data across desktop and Android (README).
13. **Local Backup & Restore** — export/import data via portable JSON files (README).
14. **Google account integration** — personalized YouTube Music content (README).
15. **Spotify integration** — access library and import playlists (README).
16. **Discord Rich Presence** — share current listening activity (README).
17. **ListenBrainz scrobbling** — track listening activity (README).
18. **Extensible module sources** — customize music sources and integrations (README).
19. **Apple Music-inspired interface** — refined desktop UI (README).
20. **Immersive Artist Motion** — animated artist backgrounds, adaptive colors, artist wordmarks (README).
21. **Animated album artwork & Spotify Canvas** — motion visuals (README).
22. **Advanced synchronized lyrics** — animated word-level lyrics, translation, romanization (README).
23. **Classic & Centered Player layouts** — customizable fullscreen listening (README).
24. **Dynamic mesh gradients** — backgrounds from artwork colors (README).
25. **Floating Player** — playback controls with integrated lyrics and queue (README).
26. **Picture-in-Picture** — music visuals while using other apps (README).
27. **Appearance customization** — light/dark themes, typography, blur, visual effects (README).
28. **Designed for Windows & Linux** — desktop-focused layouts (README).
29. **Native Windows title bar** — integrated window controls (README).
30. **Personalized Radio & Supermix** — discovery stations and recommendations (README).
31. **BitChord Replay** — listening history, top songs/artists/albums/genres, statistics (README).
32. **Organized music library** — tabs for playlists, albums, artists, subscriptions (README).
33. **Quick Search** — `Ctrl+K` (README).
34. **Keyboard shortcuts** — playback/navigation, `Ctrl+/` for shortcut guide (README).
35. **Native media controls** — OS-level playback control (README).
36. **Unified Video Engine** — shared rendering for animated artwork, Canvas, music videos, PiP (README).
37. **Smart Memory Management** — adaptive cache and resource optimizations (README).

## License / attribution considerations for Ligeia

- **GPLv3 copyleft**: same restriction as BitChord Android. Incorporating source requires Ligeia to be GPLv3.
- **Desktop-specific features** (Cross Control, Picture-in-Picture, mesh gradients) are less relevant to a mobile-first app but could inspire mobile equivalents.
- **Do not copy** icons, artwork, or the BitChord name/logo.

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| Local music library organization (playlists, albums, artists tabs) | Beginner–Intermediate | Fits Ligeia's local-first focus. |
| Equalizer + audio controls | Intermediate | System equalizer integration on Android. |
| Offline downloads | Intermediate | Download manager pattern. |
| Gapless playback & crossfade | Intermediate | Media3/ExoPlayer capability. |
| Dynamic color from artwork | Intermediate | Material 3 palette extraction. |
| Light/dark theme toggle | Beginner | Ligeia's design system says dark is primary; light only if it doesn't compromise identity. |
| Keyboard shortcuts | Beginner | Relevant for accessibility/TV but lower priority on phone. |
| Widgets / quick controls | Beginner | Home-screen and lock-screen controls. |
