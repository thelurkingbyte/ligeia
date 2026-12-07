# Repository Research Report — ColorBlendr

## Repository metadata

| Field | Value |
|-------|-------|
| URL | https://github.com/Mahmud0808/ColorBlendr |
| Owner / Name | Mahmud0808 / ColorBlendr |
| Default branch | `master` (README references master branch) |
| Platform | Android |
| Language | Kotlin |
| Framework | Jetpack Compose (inferred from Android project), KSP |
| Architecture | Multi-module: `:app`, `:devapp`, `:systemstubs`, `:libadb`, `:colorpickerdialog`, `:materialcolorutilities` |
| Playback / media | N/A — not a music player; a Material You color customization tool |
| Permissions | READ_EXTERNAL_STORAGE (<=32), WRITE_EXTERNAL_STORAGE (<=32), MANAGE_EXTERNAL_STORAGE, READ_MEDIA_IMAGES, POST_NOTIFICATIONS, FOREGROUND_SERVICE, FOREGROUND_SERVICE_SPECIAL_USE, RECEIVE_BOOT_COMPLETED, WAKE_LOCK, QUERY_ALL_PACKAGES, REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, INTERNET, ACCESS_WIFI_STATE; `READ_PHONE_STATE` removed |
| Integrations | Root, Shizuku, Wireless ADB (for applying system colors); Tasker/MacroDroid/Automate integration via broadcast; FabricatedOverlay API (root mode); ShizukuProvider; Crowdin translations; community theme gallery |
| Notable dependencies | AGP, Kotlin, KSP, Compose, libadb, Material Color Utilities, Shizuku, FabricatedOverlay |
| Maintenance status | On F-Droid and IzzyOnDroid; releases on GitHub; has crowdin.yml for translations; docs/contributors.md and docs/translators.md |
| Setup constraints | Android 12+ ROM with Material You support; Root/Shizuku/Wireless ADB environment for full features; `local.properties` with `sdk.dir` |
| License | **GPLv3** (copyleft). Copyright DrDisagree (Mahmudul Hasan Khan). |

## Confirmed features (traced to README)

1. **Generate palettes from wallpaper** — README Features → Color sources.
2. **Pick seed color or basic colors** — README.
3. **Live preview before applying** — README.
4. **Accent/background saturation and lightness sliders** — README Features → Fine-tuning.
5. **Monet style presets** — TONAL_SPOT, VIBRANT, EXPRESSIVE, RAINBOW, FRUIT_SALAD, SPRITZ, MONOCHROMATIC, FIDELITY, CONTENT, CMF (README Tasker integration).
6. **Pitch black theme** — README.
7. **Tinted text color** — README.
8. **Custom secondary and tertiary colors** — README.
9. **Manual per-shade color overriding** — README.
10. **Separate light/dark mode configurations** — README.
11. **Extra tweaks** — color spec version, screen-off updates, darker/semi-transparent Pixel launcher icons (README).
12. **Community creations** — browse, apply, upvote, share themes (README).
13. **Backup and restore** — entire setup to a file (README).
14. **Root / Shizuku / Wireless ADB modes** — README Requirements; `FabricatedOverlay` API (root), adb commands (non-root) (README FAQ).
15. **Tasker integration** — broadcast `com.drdisagree.colorblendr.action.APPLY_CONFIG` with extras for seedColor, randomColor, wallpaperColors, monetStyle, accentSaturation, backgroundSaturation, backgroundLightness, pitchBlack, accurateShades, config JSON (README).
16. **Anonymous community submissions** — no account/personal data; human review before publishing (README).
17. **Translation via Crowdin** — README Translation section.

## License / attribution considerations for Ligeia

- **GPLv3 copyleft**: same restriction. Incorporating source requires Ligeia to be GPLv3.
- **Not a music player** — ColorBlendr is a system-theming tool, so its features are about Material You color customization, not playback.
- **Relevant to Ligeia**: dynamic theming concepts (palette generation, Monet presets, per-shade overrides) could inspire Ligeia's design system theming, but Ligeia's gothic palette is deliberately distinct from Material You.
- **Root/Shizuku/ADB** — Ligeia should not require root per AGENTS.md §3 (request only genuinely needed permissions; prefer SAF/system media access).

## Adaptation ideas for Ligeia (with complexity)

| Idea | Complexity | Notes |
|------|-----------|-------|
| Dynamic color palette generation from album art | Intermediate | Material Color Utilities; adapt to gothic ink/ivory/oxblood palette. |
| Theme presets (gothic variants) | Beginner | Ligeia's design system could offer curated gothic themes. |
| Per-shade color overrides | Intermediate | UI customization; lower priority. |
| Backup/restore settings to file | Beginner | Local JSON export/import; fits privacy focus. |
| Tasker/automation integration | Beginner | Broadcast receiver pattern; accessibility/automation. |
| Root/Shizuku/ADB theming | Not applicable | Ligeia should not require root. |
