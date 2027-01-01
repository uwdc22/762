# 762 Client — Fabric 1.21.11

A client-side starter with a custom dark charcoal/red menu. Press **Right Shift** in-game to open it; press **Esc** or the **CLOSE** button to close it.

## Build with GitHub Actions

1. Upload the entire project contents to the root of your GitHub repository (keep `.github/workflows/build.yml`).
2. Open **Actions** and run **Build 762 Client** (or push a commit to `main`).
3. Open the successful run and download the `762-client-1.21.11` artifact.
4. Extract the downloaded artifact ZIP; the Fabric `.jar` is inside.
5. Put the `.jar` in the `mods` folder of a Minecraft 1.21.11 Fabric profile with Fabric API installed.

## Notes

- Fabric requires mod IDs to begin with a lowercase letter. This project uses `client762`.
- The menu uses a custom-drawn background and intentionally does not call Minecraft's blur background renderer. This avoids the previous `Can only blur once per frame` crash.
- The listed settings are interface placeholders only. Their underlying visual effects are not implemented in this starter build.
- Requires Java 21, Minecraft 1.21.11, Fabric Loader, and Fabric API.
