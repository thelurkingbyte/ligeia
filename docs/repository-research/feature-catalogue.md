# Consolidated Feature Catalogue — Ligeia Repository Research

This catalogue summarises features observed across the six repositories in `repos.md`, separated into **confirmed** (traced to README + code/manifest) and **suspected/unverified** (README-only or subjective claims). It is the basis for the feature-approval protocol in AGENTS.md §5: features are presented to the owner in batches, and none are implemented until explicitly approved.

## Source repositories

| # | Repository | Platform | Language | License | Relevance to Ligeia |
|---|-----------|----------|----------|---------|---------------------|
| 1 | kushagrasinghx/BitChord | Android (+desktop/TV/Wear) | Kotlin | GPLv3 | Core music-player reference |
| 2 | Bntagaaa/BitChord-Desktop-Revived | Desktop (Win/Linux) | Kotlin | GPLv3 | Desktop UI / library organisation ideas |
| 3 | rukamori/ArchiveTune | Android (+TV/Auto) | Kotlin | GPLv3 | Core music-player reference |
| 4 | EchoMusicApp/Echo-Music | Android (+TV/Auto) | Kotlin | GPL-3.0 | Core music-player reference |
| 5 | EchoMusicApp/Desktop | Desktop (macOS/Win/Linux) | Go | GPL-3.0 | Desktop UI / equalizer / stats ideas |
| 6 | Mahmud0808/ColorBlendr | Android | Kotlin | GPLv3 | Theming / design-system ideas (not a music player) |

## Confirmed features (traced to code/manifest)

### A. Local & on-device playback (core — aligns with Ligeia's local-first direction)

| Feature | Source repo(s) | Code / manifest trace | Complexity |
|---------|---------------|----------------------|------------|
| Local file / local song playback | BitChord, ArchiveTune, Echo-Music | Audio `audio/*` + `application/ogg/flac` intent filters; `READ_MEDIA_AUDIO` (BitChord AndroidManifest.xml:269-278; ArchiveTune :178-188) | Beginner |
| Read media across device | BitChord, ArchiveTune, Echo-Music | `READ_MEDIA_AUDIO` + `READ_EXTERNAL_STORAGE` (<=32) | Beginner |
| Background playback (foreground service) | BitChord, ArchiveTune, Echo-Music | `PlaybackService`/`MusicService` with `foregroundServiceType="mediaPlayback"`, implements `MediaSessionService`+`MediaLibraryService`+`MediaBrowserService` (BitChord :608-617; ArchiveTune :249-259; Echo-Music :485-496) | Intermediate |
| Offline downloads | BitChord, ArchiveTune, Echo-Music | `DownloadService`/`ExoDownloadService` with `dataSync`; WorkManager `SystemForegroundService` recovery (BitChord :656-667; ArchiveTune :261-269; Echo-Music :498-506) | Intermediate |
| Media button / headset controls | BitChord, ArchiveTune, Echo-Music | `MediaButtonReceiver` exported (BitChord :644-650; ArchiveTune :310-316; Echo-Music :529-534) | Beginner |
| Audio focus / Bluetooth connect | ArchiveTune, Echo-Music | `BLUETOOTH_CONNECT` + `BLUETOOTH` (<=30); `MODIFY_AUDIO_SETTINGS` | Beginner |
| Pause on mute / resume on Bluetooth | Echo-Music | README Smart Playback (audio focus listener) | Beginner |
| USB DAC / bit-perfect output | BitChord, ArchiveTune | `android.hardware.usb.host` (not required) + `MODIFY_AUDIO_SETTINGS` | Intermediate |

### B. Playback quality & controls

| Feature | Source repo(s) | Code / manifest trace | Complexity |
|---------|---------------|----------------------|------------|
| Gapless playback | BitChord, ArchiveTune, Echo-Music | README (all three); ExoPlayer capability | Intermediate |
| Crossfade | BitChord, ArchiveTune, Echo-Music, Echo-Desktop | README (all four); ExoPlayer `ConcatenatingAdaptiveMediaSource` | Intermediate |
| Playback speed (0.5×–2.0×) | BitChord, ArchiveTune, Echo-Desktop | README; ExoPlayer capability | Intermediate |
| Skip silence | BitChord | README | Intermediate |
| Sleep timer | BitChord | README | Beginner |
| Equalizer (system) | BitChord, ArchiveTune, Echo-Music, Echo-Desktop | README; `DISPLAY_AUDIO_EFFECT_CONTROL_PANEL` query (ArchiveTune :32-35) | Intermediate |
| Spatial audio | ArchiveTune | README | Intermediate |
| EBU R128 loudness normalization | ArchiveTune | README | Intermediate |
| Tempo / pitch controls | ArchiveTune | README | Intermediate |
| Hi-Res / lossless (FLAC/ALAC) | BitChord, ArchiveTune, Echo-Music | README; extension sources (Echo-Music lossless-extension) | Intermediate–Advanced |

### C. Library & organisation

| Feature | Source repo(s) | Code / manifest trace | Complexity |
|---------|---------------|----------------------|------------|
| Playlists / albums / artists tabs | BitChord-Desktop-Revived, ArchiveTune, Echo-Music | README; `ui/screens/playlist/`, `library/` (ArchiveTune) | Beginner–Intermediate |
| Liked songs / subscriptions | ArchiveTune | README | Beginner |
| Local backup/restore (JSON) | BitChord-Desktop-Revived, ArchiveTune, ColorBlendr | README; `RestoreBackupFileActivity` + `application/octet-stream` (ArchiveTune :215-231) | Beginner |
| Online backup/restore | ArchiveTune, Echo-Music | README | Intermediate |
| Listening history & stats | ArchiveTune, Echo-Music, Echo-Desktop | README; `StatsScreen.kt` (ArchiveTune) | Beginner |
| Import playlists from Spotify | ArchiveTune, Echo-Desktop | README | Intermediate |

### D. UI & visual identity

| Feature | Source repo(s) | Code / manifest trace | Complexity |
|---------|---------------|----------------------|------------|
| Multiple launcher icon alternates | BitChord (20+ aliases), Echo-Music (15+ aliases) | Activity-alias pattern (BitChord :286-606; Echo-Music :227-445) | Beginner |
| Dynamic color from artwork | ArchiveTune, Echo-Desktop, ColorBlendr | Material Color Utilities (ArchiveTune acknowledgments); `Theme.ArchiveTune` | Intermediate |
| Multiple player styles / themes | ArchiveTune (11 styles, 8 backgrounds), Echo-Music | README; `ui/theme/` | Intermediate |
| Home-screen widgets (multiple sizes) | BitChord (3), ArchiveTune (11+), Echo-Music (10+) | `*WidgetReceiver` + `APPWIDGET_UPDATE` (BitChord :699-734; ArchiveTune :325-467; Echo-Music :541-728) | Beginner–Intermediate |
| Quick Settings tile | ArchiveTune, Echo-Music | `BIND_QUICK_SETTINGS_TILE` (ArchiveTune :277-285; Echo-Music :781-790) | Beginner |
| Animated artwork / canvas | BitChord, ArchiveTune, Echo-Music | `:canvas` modules; `Animated album canvas` README | Intermediate |
| Frosted-glass / translucent UI | BitChord | README (Haze, Material 3) | Intermediate |
| Lyrics (word-synced, multiple providers) | BitChord, ArchiveTune, Echo-Music | README; `:lyrics:*` modules (ArchiveTune); `betterlyrics`/`lrclib`/`simpmusic` (Echo-Music) | Intermediate |
| AI lyrics translation | Echo-Music | README; external API key (API-Route/AI/ML API) | Advanced |
| Music recognition | ArchiveTune, Echo-Music | `RECORD_AUDIO` + `FOREGROUND_SERVICE_MICROPHONE` + QS tile (ArchiveTune :277-285; Echo-Music :770-790) | Advanced |

### E. Connectivity & integrations

| Feature | Source repo(s) | Code / manifest trace | Complexity |
|---------|---------------|----------------------|------------|
| Google account sign-in (YouTube Music) | BitChord, ArchiveTune, Echo-Music | README | Intermediate |
| Spotify integration | BitChord, BitChord-Desktop-Revived, ArchiveTune, Echo-Music | README | Intermediate |
| Discord Rich Presence | BitChord, BitChord-Desktop-Revived, ArchiveTune, Echo-Music | README | Intermediate |
| Last.fm / ListenBrainz scrobbling | BitChord, ArchiveTune, BitChord-Desktop-Revived | README; `:lastfm` module (ArchiveTune) | Intermediate |
| Android Auto | BitChord, ArchiveTune, Echo-Music | `com.google.android.gms.car.application` + `automotive_app_desc` (BitChord :115-117; ArchiveTune :243-247; Echo-Music :537-538) | Advanced |
| Chromecast / Cast | BitChord, ArchiveTune, Echo-Music | `CastOptionsProvider` meta-data (BitChord :779-781; Echo-Music :575-582) | Advanced |
| Link handling (YouTube, custom schemes) | BitChord, ArchiveTune, Echo-Music | VIEW intent filters + autoVerify (BitChord :200-248; ArchiveTune :104-157; Echo-Music :122-211) | Beginner |
| Share → app | BitChord, ArchiveTune, Echo-Music | SEND text/plain filter (BitChord :256-260; ArchiveTune :165-171; Echo-Music :214-220) | Beginner |
| LAN sync / handoff (phone ↔ desktop) | Echo-Music, Echo-Desktop | Echo Connect: mDNS `_echomusic._tcp.` + local HTTP JSON; 6-digit pairing (README; `docs/ECHO_CONNECT.md`) | Advanced |
| Pluggable extension / module sources | BitChord, ArchiveTune, Echo-Music | README; `.arch` packages (ArchiveTune `MODULES.md`); extension servers (Echo-Music) | Advanced |

### F. Theming & design (ColorBlendr — most relevant to Ligeia's gothic identity)

| Feature | Source repo | Code / manifest trace | Complexity |
|---------|-------------|----------------------|------------|
| Palette generation from image | ColorBlendr | `materialcolorutilities` module; wallpaper-based colors | Intermediate |
| Theme presets (Monet styles) | ColorBlendr | 10 presets listed in Tasker extras (README) | Beginner |
| Per-shade color overrides | ColorBlendr | README Fine-tuning | Intermediate |
| Separate light/dark configs | ColorBlendr | README | Beginner |
| Backup/restore settings to file | ColorBlendr | README | Beginner |
| Tasker/automation broadcast | ColorBlendr | `com.drdisagree.colorblendr.action.APPLY_CONFIG` (README) | Beginner |

## Suspected / unverified features (README-only or subjective)

| Feature | Source repo | Status | Notes |
|---------|-------------|--------|-------|
| "Ad-free playback" | BitChord, ArchiveTune, Echo-Music | Unverified | Depends on YouTube Music source parsing; not independently traceable |
| "Fast startup / lightweight" | ArchiveTune | Subjective | No code trace |
| Automix (Beta) — DJ beat-matching | BitChord | README only | No code traced |
| Apple-like lyrics animation | BitChord | Credits `binimum/am-lyrics` | No code traced |
| Bit-perfect USB exclusive output | BitChord, ArchiveTune | Partial | Manifest has USB host + `MODIFY_AUDIO_SETTINGS`; exclusive output not traced |
| AI Lyrics translation | ArchiveTune, Echo-Music | External dependency | Requires API key + external service |
| Echo Brain recommendations | Echo-Music | README only | On-device claim, not traced |
| Music DNA (Genius + Wikipedia) | Echo-Music | README only | External APIs |

## Feature clusters recommended for owner review

**Cluster 1 — Foundation (local-first, beginner-friendly):**
- Local file playback via MediaStore/SAF
- Background playback via Media3 MediaSessionService
- Media button / headset controls
- Pause on mute / resume on Bluetooth
- Sleep timer
- Local backup/restore to file
- Listening history & stats

**Cluster 2 — Playback quality (intermediate):**
- Gapless playback
- Crossfade
- Playback speed
- Equalizer (system)
- Hi-Res / lossless support (deferred — needs extension source)

**Cluster 3 — UI & identity (beginner–intermediate):**
- Multiple launcher icon alternates (gothic variants)
- Home-screen widgets (gothic-styled)
- Quick Settings tile
- Dynamic color from album art (adapted to gothic palette)
- Theme presets (gothic variants)
- Animated artwork / canvas

**Cluster 4 — Lyrics (intermediate, network-dependent):**
- Word-synced lyrics (multiple providers)
- Defer AI translation (external API key)

**Cluster 5 — Advanced / deferred:**
- Music recognition (microphone + external API)
- Android Auto / Cast (Google services)
- LAN sync / handoff (mDNS + local HTTP)
- Pluggable module/extension sources
- Offline downloads (download manager)

## License summary for Ligeia

All six repositories are **GPLv3 / GPL-3.0** (copyleft). Key implications:
- If Ligeia copies or adapts **source code** from any of these repos, Ligeia must also be licensed GPLv3 and provide Corresponding Source.
- **Ideas and features** (not code) are not copyrightable — reimplementing independently is fine.
- **Assets** (icons, artwork, logos, fonts, names) are generally NOT under GPLv3 and must not be copied. Each repo's trademarks/branding are explicitly reserved.
- Ligeia's own license choice is still open; this catalogue exists to inform the owner before any decision.

## Next step

Present these clusters to the owner in batches and ask which features to approve. Record decisions in `docs/FEATURE_DECISIONS.md`. Do not implement anything until approved.
