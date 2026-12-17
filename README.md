# VOID CLIENT — Fabric 1.21.11

A red/black client-side utility menu starter for Minecraft Java Edition.

## Included
- Right Shift opens/closes the menu.
- Working ON/OFF buttons for HUD, totem alert, elytra status, player list, critical-hit indicator, and CPS display settings.
- Settings are currently in-memory and reset when the game restarts.

## Important status
This ZIP contains the Gradle source project, not a compiled JAR. It has not been built or tested in a Minecraft installation. Build it with Java 21 and Gradle using `gradle build` after confirming the configured Fabric Loom / Loader / API versions are available for your environment.

The current toggles are UI/settings scaffolding; the HUD modules still need their rendering and game-state logic implemented. It does not include aimbot, automatic attacks, or combat automation. Client mods also cannot reliably read server-side OP permissions unless the server exposes that information.

## Build
1. Install Java 21.
2. Open this folder in IntelliJ IDEA as a Gradle project.
3. Run `gradle build`.
4. If the build succeeds, the mod JAR will be in `build/libs/`.
