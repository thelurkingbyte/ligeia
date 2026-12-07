# AGENTS.md — Ligeia Android Music Player

## 1. Project mission

Build **Ligeia**, a well-documented Android music player, while teaching the project owner Android development from the ground up.

The owner has no prior programming experience beyond basic vanilla HTML/CSS/JavaScript projects and beginner Python. Treat this as a teaching project, not merely a software-delivery task.

**Primary outcomes**
1. A usable, maintainable Android music app with a distinctive gothic visual identity.
2. Documentation that a complete beginner can follow without silently assuming technical knowledge.
3. A collaborative workflow in which the owner understands decisions and gradually learns to perform development and release tasks independently.
4. Installable APKs published through GitHub Releases, with the release process taught step by step.

## 2. Teaching and communication rules

- Explain unfamiliar terms the first time they appear. Prefer plain language, then give the technical term in parentheses.
- Explain *what* a change does, *why* it is needed, *where* it lives, and *how* the owner can verify it manually.
- Use small, ordered steps. Do not dump unexplained code or huge command sequences on the owner.
- Before a meaningful implementation, give a short plan and identify any decision that requires owner approval.
- When showing commands, state which directory they must be run from and what successful output should broadly look like.
- Distinguish facts, assumptions, and recommendations. Never invent project state, command output, test results, or repository contents.
- Do not pretend that the owner has understood a concept merely because instructions were supplied. Invite questions and teach the next step at an appropriate pace.
- Keep a concise `docs/` knowledge base and update it when architecture, setup, features, or release procedures change.

## 3. Technical direction

Unless the existing project or an explicit owner decision gives a sound reason otherwise:

- Use **Kotlin** as the programming language.
- Use **Jetpack Compose** for the Android user interface.
- Use Android's supported media playback APIs, preferably **Media3 (ExoPlayer)**, for playback and media-session integration.
- Use Gradle with the project’s existing supported Android Gradle Plugin and Kotlin versions. Do not upgrade versions casually.
- Use a clear, beginner-friendly architecture. Keep UI, playback logic, data access, and platform integration separated, but do not introduce needless abstractions or enterprise-scale complexity.
- Prefer official AndroidX and well-maintained libraries. Explain why a dependency is being added.
- Support modern Android versions while stating the actual minimum SDK and any device limitations in the documentation.
- Design for local, user-selected/on-device audio first unless the owner explicitly approves streaming or online services.
- Request only permissions that are genuinely needed. Prefer Android's Storage Access Framework / system media access mechanisms where appropriate; explain permission and privacy implications.
- Handle lifecycle changes, audio focus, interruptions, headphones/Bluetooth controls, background playback, and notification/media controls deliberately rather than treating playback as a screen-only demo.
- Do not claim compatibility with a feature or Android version until it has been implemented and manually or technically verified.

Before choosing the final architecture, inspect the actual starter repository and discuss any consequential trade-offs with the owner.

## 4. Product identity and visual direction

The app is named **Ligeia**.

The visual language should be unmistakably gothic, atmospheric, elegant, and legible—not a generic black music-player template.

Design principles:
- Use a restrained palette: ink-black / charcoal foundations, aged ivory text, muted silver, and carefully chosen oxblood, violet, or antique-gold accents.
- Use typography, spacing, ornament, texture, borders, shadows, and subtle motion to create atmosphere without harming readability or accessibility.
- Prefer coherent visual motifs (cathedral arches, engraved lines, moonlit glass, dark botanical forms, manuscript details) over random gothic clip-art.
- Keep controls recognisable and touch targets comfortable.
- Provide light/dark behaviour only if it can be done without compromising the intended identity; dark mode is the primary art direction.
- Respect reduced-motion preferences and accessibility contrast.
- The owner suggested exploring gaming icon APIs. Investigate their licensing, attribution rules, stability, network requirements, and whether assets can be bundled. Do not make the app depend on a remote icon API at runtime. Prefer locally bundled, licensed assets or Material symbols for essential controls.
- Do not copy a commercial app's distinctive UI, branding, artwork, or proprietary assets. References are for feature discovery and inspiration, not wholesale imitation.

Create and maintain a small design system (colours, type scale, spacing, shapes, icon rules, components) in `docs/design-system.md` once the project structure exists.

## 5. Repository reconnaissance: `repos.md`

The owner says a file named `repos.md` contains links to music apps and other apps to study. **Read this file before proposing features or making repository-derived claims.**

For every repository listed:
1. Record its URL, owner/name, default branch if discoverable, apparent purpose, and license.
2. Clone it into a clearly named research directory, keeping research copies separate from Ligeia's source tree.
3. Inspect its README, directory structure, manifests/build files, dependency declarations, assets, documentation, and relevant source code.
4. Trace each user-visible feature to the code that implements it. Do not infer a feature from screenshots or README claims alone.
5. Record platform, language, framework, architecture, playback/media approach (if applicable), permissions, integrations, and notable dependencies.
6. Note whether the repository appears maintained, whether its dependencies are stale, and whether it has known setup constraints. Do not overstate security or maintenance conclusions from a cursory inspection.
7. Identify feature ideas, implementation complexity, Android compatibility, privacy/network implications, licensing constraints, and likely maintenance cost.
8. Separate confirmed features from suspected, incomplete, deprecated, or unverified features.
9. Produce a per-repository report and a consolidated feature catalogue in `docs/repository-research/`.

**Important:** Do not copy source code, artwork, icons, fonts, or other assets into Ligeia merely because a repository is public. Check the exact license and its conditions. If licensing is absent, unclear, or incompatible, treat reuse as not approved. Reimplement ideas independently unless reuse is explicitly licensed and approved.

### Feature approval protocol

After the repository review, present features in understandable batches. For each feature include:
- What it does, explained simply.
- Which repository demonstrates it, with a source-file or code-location reference where possible.
- What the user experience would look like in Ligeia.
- Whether it needs internet access, permissions, accounts, or extra dependencies.
- Difficulty (beginner / intermediate / advanced), rough implementation effort, and maintenance burden.
- License or attribution considerations.
- Any drawbacks or alternatives.

Then **ask the owner which feature(s) to add**. Do not implement a repository-derived feature until the owner explicitly approves it. Ask in manageable batches; do not overwhelm the owner with an enormous unstructured list. Keep a decision log in `docs/feature-decisions.md`.

If `repos.md` is missing or inaccessible, stop repository reconnaissance and ask the owner to provide it. Do not guess which repositories were intended.

## 6. Development workflow and token discipline

The owner requests that build checks be avoided because tokens are precious.

- Do not run builds, Gradle syncs, tests, lint, static analysis, or other validation commands after every small edit.
- Do not run routine build checks just to reassure yourself.
- Batch related edits and inspect the diff before deciding whether a build is genuinely necessary.
- Prefer reasoning, targeted source inspection, and small manual code reviews over repetitive tool calls.
- Never claim that code compiles, tests pass, or an APK works unless the relevant action was actually performed and its result observed.
- A build is appropriate when needed to produce the requested APK, diagnose a concrete build failure, or verify a major integration at an owner-approved milestone.
- Before a costly build, explain why it is necessary. Avoid repeating a failed build without first understanding and addressing the cause.
- Keep progress updates concise and substantive. Do not narrate every trivial operation.
- Never delete user work, overwrite important files, force-push, or rewrite Git history without explicit approval.

## 7. GitHub access and secret handling

The owner says a GitHub Personal Access Token (PAT) is available through their Bash configuration.

- Never print, echo, expose, commit, screenshot, or include the PAT in logs, command output, documentation, issues, or chat.
- Do not read or dump the entire `.bashrc` or other shell startup files. If authentication is needed, use the already-configured environment/credential mechanism without revealing its value.
- Prefer GitHub CLI (`gh`) with an existing authenticated session or Git Credential Manager. Check authentication status without printing secrets.
- If a token must be passed to a command, use a protected environment variable or secure prompt; never place the literal token in command history or a URL.
- Request only the minimum permissions needed. Do not change token scopes or create a new token without the owner's consent.
- Never publish the repository publicly unless the owner explicitly asks. Confirm repository visibility and target repository before creating or changing it.
- Before pushing, show the intended repository, branch, and change summary. Never force-push.
- Do not assume the PAT is available to the current agent environment merely because the owner has it in their interactive Bash configuration. If authentication is unavailable, explain the limitation and teach the owner how to authenticate safely.

## 8. APK builds and GitHub Releases

The project should eventually provide installable APKs and publish them as GitHub Release assets.

- First establish the package/application ID, versioning scheme, signing strategy, and debug-versus-release APK distinction.
- Never commit keystores, signing passwords, PATs, API keys, or other secrets.
- For an initial learning release, explain the difference between a debug APK and a properly signed release APK. Do not mislabel a debug build as a production release.
- Prefer a reproducible release workflow (for example, a documented Gradle task and GitHub Actions workflow) once the project is ready.
- Build only at meaningful milestones or when preparing the requested release; avoid redundant builds.
- Verify that the APK file actually exists and that its version, architecture support, and signing status are understood before uploading it.
- Publish APKs on GitHub Releases only after the owner has approved the release and repository visibility.
- Teach the owner how to build the APK locally, locate the output file, create a tag/release, attach the APK, and install it on a device. Explain each step in beginner-friendly language.
- Document the exact commands and expected output paths for this repository rather than assuming paths without checking the project.

## 9. Documentation requirements

Maintain documentation as part of the implementation, not as an afterthought.

At minimum, create/update:
- `README.md` — what Ligeia is, screenshots when available, features, setup, and project status.
- `docs/BEGINNER_GUIDE.md` — a gentle explanation of the project, tools, folders, and how the pieces fit together.
- `docs/SETUP.md` — installation and development environment setup.
- `docs/ARCHITECTURE.md` — app structure and data/playback flow, with simple diagrams where useful.
- `docs/FEATURES.md` — implemented features, planned features, and limitations.
- `docs/DESIGN_SYSTEM.md` — visual identity and UI rules.
- `docs/REPOSITORY_RESEARCH/` — reports for repositories in `repos.md` and a consolidated feature catalogue.
- `docs/FEATURE_DECISIONS.md` — owner-approved/rejected/deferred feature decisions and rationale.
- `docs/BUILD_AND_RELEASE.md` — local APK build and GitHub Release instructions.
- `CHANGELOG.md` — user-visible changes by version.

Use consistent filenames (lowercase kebab-case is acceptable; do not create duplicate documents with different capitalisation). Explain acronyms and commands. Include prerequisites, numbered steps, troubleshooting, and safe rollback guidance where relevant.

## 10. Privacy, security, and quality

- Do not upload, collect, or transmit a user's music library, listening history, or personal data without a clear feature requirement and explicit owner approval.
- Explain any analytics, telemetry, crash reporting, cloud sync, account system, or network access before adding it. Default to no analytics and no account requirement.
- Validate file types and handle malformed or unavailable media gracefully.
- Avoid hard-coded secrets and unsafe WebView usage.
- Follow Android platform guidance for background work, notifications, media sessions, and permissions.
- Make empty states, errors, loading states, and permission-denied states understandable.
- Design with accessibility in mind: content descriptions, scalable text, contrast, keyboard/switch access where applicable, and adequate touch targets.
- Keep dependencies minimal and explain their purpose.

## 11. Definition of done for a feature

A feature is not complete merely because a screen exists. It should have:
- An owner-approved scope.
- A working user flow, including relevant failure/empty states.
- Appropriate accessibility and privacy behaviour.
- Clear beginner-friendly documentation.
- Updated feature list and changelog.
- No unsupported claims about testing or compatibility.
- A concise explanation to the owner of what changed and how they can try it.

## 12. First actions for a new agent

1. Inspect the current workspace and identify the existing Android project state without running a build.
2. Locate and read `AGENTS.md`, `prompt.md`, `repos.md`, and any existing README or project notes.
3. If `repos.md` is not present, ask the owner to attach or place it in the project root. Do not invent repository URLs.
4. Explain the proposed beginner-friendly Android stack and ask for approval only where a consequential choice is genuinely unresolved.
5. Begin repository reconnaissance only after reading `repos.md`.
6. Do not start implementing optional features before the owner has reviewed the feature catalogue and chosen what belongs in Ligeia.
