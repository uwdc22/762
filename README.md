# 762 Client — Minecraft 1.21.11 Fabric

A fresh Fabric client-side starter project with a black/red 762 menu and a GitHub Actions build workflow.

## Included in this starter
- Fabric client mod metadata for Minecraft 1.21.11 / Java 21.
- Right Shift opens the 762 menu.
- Dark panel with red accent and clickable in-memory module toggles for ESP overlay, tracers, base markers, fullbright, third-person visual spin, and cosmetic preview.
- GitHub Actions workflow builds and uploads the remapped mod JAR.

## Important scope note
This is a clean starter, not a finished implementation of every feature in the original feature list. The listed visual toggles are UI/configuration scaffolding; their rendering effects, persistent settings, 3D character preview, custom sound/particle sequence, and animated title screen still need implementation and in-game testing. It does not include automated attacking or weapon/knife content.

## Build locally
1. Install Java 21.
2. Install Gradle 9.2.1 (or use a Gradle wrapper generated for this project).
3. Run `gradle clean build` in this folder.
4. Find the remapped JAR in `build/libs/`.

## Build with GitHub
1. Create a new empty GitHub repository named `762-client`.
2. Extract this ZIP and upload the *contents* of this folder to the repository root (including `.github`).
3. Commit to `main`.
4. Open **Actions** → **Build 762 Client**. Download the `762-client-1.21.11` artifact from a successful run.

The workflow is configured to build the project rather than unpack a second ZIP inside the repository.
