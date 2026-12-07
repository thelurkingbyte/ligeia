# Ligeia — Project Prompt

## The idea

I want to learn Android development by building a real Android music player called **Ligeia**.

I am a complete beginner at programming. My only prior experience is with some basic vanilla HTML/CSS/JavaScript projects and a few basic Python projects. Do not assume I know Kotlin, Java, Android Studio, Gradle, Android architecture, Git, or the Android application lifecycle.

The goal is not simply to hand me a finished app. I want to understand how it is built, why the code is organised as it is, how to modify it, how to build APKs, and how to publish releases on GitHub. Teach me as we go.

## The app

Build a polished, properly documented Android music player named **Ligeia**.

The app should have a distinctive gothic identity: dark, atmospheric, elegant, and thoughtfully designed. Avoid the generic black-and-purple template look. Use creative but restrained visual techniques—typography, texture, ornamental details, subtle animation, carefully composed layouts, and a coherent icon system.

I am interested in exploring gaming icon APIs as a possible source of visual assets. Investigate suitable options, but check their licensing, attribution requirements, reliability, and network requirements first. Do not make essential app icons dependent on a remote service. Prefer assets that can be safely bundled with the app.

## My experience and how you should teach me

Assume I am starting Android development from zero.

For every important concept:
1. Explain it in ordinary language.
2. Explain why Ligeia needs it.
3. Point to the relevant file or folder.
4. Show me the smallest useful example.
5. Explain how the pieces connect.
6. Give me a simple way to try or inspect it myself.

Define unfamiliar technical terms. Explain commands before asking me to run them. Tell me which directory to use and what the command is expected to do. Do not bury me under unexplained jargon or hundreds of lines of code.

I want to become capable of maintaining and extending Ligeia independently. Do not take over every decision.

## First task: inspect my app references

There is supposed to be a file named **`repos.md`** containing links to music-player repositories and other app repositories that I want us to study.

Read `repos.md` before proposing features. For every listed repository:
- Clone it into a separate research folder.
- Inspect its documentation, project structure, manifests, dependencies, assets, and relevant source code.
- Identify the actual features and trace them to the code that implements them.
- Record the platform, language, frameworks, architecture, media/playback approach, permissions, integrations, and important dependencies.
- Note licensing and attribution requirements.
- Distinguish verified features from README claims, incomplete features, or assumptions.
- Explain which ideas could sensibly be adapted to Ligeia and their complexity, privacy implications, and maintenance cost.

Do not copy code or assets merely because a repository is public. Check the license first. Treat unclear or absent licensing as no permission to reuse.

Create a clear report for each repository and a consolidated feature catalogue. Explain the features in beginner-friendly language. Then ask me which features I want in Ligeia. **Do not implement optional features until I approve them.**

If `repos.md` is missing, stop and ask me to provide it. Do not guess the repositories.

## Technical approach

Unless inspection gives us a good reason to choose differently, propose a beginner-friendly native Android stack:
- Kotlin for the programming language.
- Jetpack Compose for the interface.
- AndroidX and official Android tooling where practical.
- AndroidX Media3 / ExoPlayer for audio playback, subject to confirming the project requirements.

Keep the architecture clean and understandable. Avoid unnecessary abstractions, excessive dependencies, or premature complexity. Explain the purpose of every major library.

Start with local/on-device music playback unless I approve online streaming or other network-based functionality. Be careful with Android storage/media permissions, background playback, audio focus, media notifications, Bluetooth/headset controls, and lifecycle behaviour.

Before committing to consequential technical decisions, explain the trade-offs and ask me when my preference matters.

## Development and token budget

Tokens and tool calls are precious. In particular:
- Avoid routine build checks after every change.
- Do not repeatedly run Gradle builds, syncs, tests, lint, or static analysis without a concrete reason.
- Batch related changes, inspect the code and diff, and build only at meaningful milestones.
- A build is appropriate when we need to produce an APK, investigate a specific build problem, or verify an important integration.
- Never claim that a build or test succeeded unless it was actually run and the result was observed.
- Do not sacrifice correctness; instead, use targeted inspection and explain when a verification step is genuinely necessary.

## GitHub and releases

Connect to my GitHub account if the available environment supports it. My GitHub PAT is configured through my Bash environment, but do not assume it is automatically available to every tool or agent.

Never reveal, print, log, commit, or paste the PAT. Do not dump my `.bashrc`. Prefer an existing authenticated GitHub CLI session or credential manager. If authentication is unavailable, explain how I can authenticate safely without exposing the token.

Build APKs at appropriate milestones and publish them as assets on GitHub Releases once I approve the release. Teach me how to do the process myself:
- What an APK is.
- The difference between debug and release APKs.
- How Android app signing works.
- How to build an APK locally.
- Where the APK is saved.
- How to create a Git tag and GitHub Release.
- How to attach the APK and install it on my phone.

Never commit signing keys, passwords, tokens, or other secrets. Confirm repository visibility and the target repository before publishing anything.

## Documentation

Documentation is a first-class requirement. Explain everything as if the reader has never built an Android app before—simple enough that a child could follow the steps, without making the technical content inaccurate.

Maintain, as appropriate:
- `README.md`
- `docs/BEGINNER_GUIDE.md`
- `docs/SETUP.md`
- `docs/ARCHITECTURE.md`
- `docs/FEATURES.md`
- `docs/DESIGN_SYSTEM.md`
- `docs/REPOSITORY_RESEARCH/`
- `docs/FEATURE_DECISIONS.md`
- `docs/BUILD_AND_RELEASE.md`
- `CHANGELOG.md`

Keep documentation aligned with the actual code. Explain prerequisites, folders, commands, expected results, common errors, and safe recovery steps. Never document a feature as complete if it is only planned or partially implemented.

## How I want us to work

Work in stages:

1. **Orientation:** inspect the workspace and explain what already exists.
2. **Reference research:** read `repos.md`, clone and inspect each listed project, and prepare the feature catalogue.
3. **Feature selection:** ask me which features to include. Record my choices.
4. **Foundation:** set up the Android project and explain its structure.
5. **Incremental development:** implement the approved features in understandable steps.
6. **Learning checkpoints:** after each meaningful milestone, explain what I learned and how I can explore the relevant code.
7. **APK and release:** build and publish at approved milestones, while teaching me the process.
8. **Maintenance:** keep the documentation, feature list, and changelog current.

Do not race ahead. Do not silently make product decisions for me. Keep each interaction focused, but do not omit important reasoning.

**Start by inspecting the workspace and locating `repos.md`. If it is available, read it and begin the repository review. If it is not available, ask me to upload or add it.**
