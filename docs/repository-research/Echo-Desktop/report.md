# Repository Research Report — Echo-Desktop

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/EchoMusicApp/Desktop |
| Owner / Name | EchoMusicApp / Desktop |
| Default branch | Not specified (assumed `main`) |
| Platform | Desktop (macOS, Windows, Linux) |
| Language | Go |
| Framework | `mygo` (egoist/mygo) for native UI with hardware-accelerated rendering; Bazel (`BUILD.bazel`, `MODULE.bazel`) |
| Architecture | Single Go module: `internal/`, `platforms/`, `resources/`, `scripts/`, `tools/`; `main.go` entrypoint |
| Playback / media | YouTube Music streaming, offline cache/downloads, on-device listening history & stats, 10-band equalizer (31 Hz–16 kHz), loudness normalization, crossfade, playback speed, audio output switching, bundled media tools (`yt-dlp`, `ffmpeg`, `QuickJS`) |
| Permissions | N/A (desktop app; no Android manifest) |
| Integrations | Echo Connect (LAN sync/handoff with Echo Music Android via mDNS `_echomusic._tcp.` + local HTTP/1.1 JSON API), MacBook notch & menu bar player, Discord Rich Presence, local MCP AI control, release update notifications |
| Notable dependencies | Go 1.27.3, mygo 0.9.0, sentry-go, ebitengine/oto (audio), fsnotify, go-macos/objc, godbus/dbus, golang.org/x/image/sys/net/sync/text/crypto, yt-dlp (Unlicense), FFmpeg (LGPL/GPL), QuickJS (MIT) |
| Maintenance status | Actively maintained; releases on GitHub and desktop.echomusic.fun; has CHANGELOG.md, SECURITY.md, CONTRIBUTING.md |
| Setup constraints | Go 1.27+, `curl`/`tar`/`unzip` for fetching media tools; `go tool mygo build -platform <target>`; `./scripts/fetch-tools.sh <platform>` |
| License | **GPL-3.0** (copyleft). Forked from Meiro (elianiva/meiro). Third-party tools have separate licenses (yt-dlp Unlicense, FFmpeg LGPL/GPL, QuickJS MIT). |

## Confirmed features (traced to README)

1. **Native Go + Hardware UI** — compiled native binary, GPU-accelerated rendering, fast cold starts (README Features).
2. **MacBook Notch & Menu Bar Players** — compact notch island with wavy progress scrubber + live lyric line; menu bar/tray mini player with Up Next queue (README).
3. **Full-Screen 3D Art & Synced Lyrics** — cursor-reactive 3D tilted album art with specular highlight; big left-aligned synced lyrics with click-to-seek (README).
4. **Podcasts & Library Workspace** — browse podcasts, episodes, Explore, Home, Library, Downloads; `⌘K` search (README).
5. **10-Band Equalizer & Audio Controls** — real-time EQ with presets, loudness normalization, crossfade, playback speed, audio output switching (README).
6. **Material You & Dynamic Themes** — Monochrome, Tonal Spot, Vibrant, Expressive, Gradient Aurora palettes; artwork color extraction; Matugen support (README).
7. **Offline Cache, Downloads & Listening Stats** — automatic song caching, offline track downloads, on-device history & stats (README).
8. **Discord Rich Presence** — share listening activity (README).
9. **Local MCP AI control** — AI control via local MCP server (README).
10. **Echo Connect (LAN Continuity & Sync)** — pair with Echo Music Android via 6-digit code; handoff playback at exact millisecond; remote-control either device; auto-login Google account; sync local playlists, Spotify playlists, podcast progress every 5 min (README).
11. **Release Update Notifications** — checks release tags, opens update page when newer version available (README).
12. **Keyboard shortcuts** — `⌘K`/`⌘F` search, `⌘1`/`⌘2`/`⌘3` nav, `⌘,` settings, `⌘R` refresh, `Esc` close/fullscreen, `⌘=`/`⌘-`/`⌘0` zoom (README).
13. **Prebuilt installers** — macOS (.dmg), Windows (.exe/.zip portable), Linux (.AppImage/.deb/.rpm/.tar.gz/.flatpak) (README Downloads).
14. **Privacy docs** — `docs/PRIVACY.md` for local data + optional anonymous install ping (README).
15. **Security policy** — `SECURITY.md` for vulnerability reporting (README).

## License / attribution considerations for Ligeia

- **GPL-3.0 copyleft**: same restriction. Incorporating source requires Ligeia to be GPL-3.0. Echo-Desktop is Go, not Kotlin/Android, so direct code reuse is not applicable to Ligeia anyway.
- **Forked from Meiro** — upstream copyright preserved.
- **Third-party tools** (yt-dlp, FFmpeg, QuickJS) have separate licenses; Ligeia would not bundle these.
- **Desktop-specific features** (notch player, menu bar, 3D art) are not directly applicable to a phone-first app.

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| 10-band equalizer | Intermediate | System equalizer integration on Android. |
| Crossfade | Intermediate | ExoPlayer capability. |
| Playback speed | Beginner–Intermediate | ExoPlayer capability. |
| Audio output switching | Beginner–Intermediate | Bluetooth/USB routing. |
| Listening history & stats | Beginner | Local database; fits privacy focus. |
| Offline cache/downloads | Intermediate | Download manager pattern. |
| Dynamic themes from artwork | Intermediate | Material 3 color extraction; adapt to gothic palette. |
| Keyboard shortcuts / accessibility | Beginner | Relevant for switch access/TV. |
| LAN sync/handoff (Echo Connect equivalent) | Advanced | mDNS + local HTTP; optional/deferred. |
| Release update notifications | Beginner | Check GitHub tags; simple to add. |
