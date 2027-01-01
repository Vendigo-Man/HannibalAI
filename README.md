# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.1`
- Main package: `com.vendigoman.hannibalai`

## Current status

**Stage 3 — revised custom GeckoLib model and animations (0.2.1).**

The current test implementation includes:
- Registered peaceful Hannibal entity (`hannibalai:hannibal`).
- Spawn egg in the vanilla Spawn Eggs creative tab.
- A custom blocky humanoid model with centered legs and aligned shoes, dark hair, face details, formal charcoal suit, white shirt, and burgundy tie.
- Corrected UV assignments for the shirt, lapels, cuffs, tie, and buttons.
- An opaque, revised 128x128 texture atlas to avoid transparent or mismatched material patches.
- A 128x128 pixel-art texture atlas.
- GeckoLib head tracking so Hannibal can look toward nearby players.
- Idle breathing and arm movement.
- A walking cycle with coordinated arms and legs.
- Basic wandering, looking around, and a greeting when interacted with.
- English and Russian display names.

This is the first custom model pass. The final higher-detail face, refined clothing geometry, facial expressions, sitting, reading, and Wendigo model/animations are planned for later stages.

## Requirements

- 64-bit JDK 17 for development
- Minecraft 1.20.1
- Minecraft Forge 47.4.29
- GeckoLib Forge 1.20.1 version 4.8.6
- Internet connection for Gradle to download build dependencies

## Build

On Windows:

```powershell
.\gradlew.bat build
```

On macOS/Linux:

```bash
./gradlew build
```

The distributable JAR is created in `build/libs/`.

## Run the development client

Windows:

```powershell
.\gradlew.bat runClient
```

macOS/Linux:

```bash
./gradlew runClient
```

## Test in Minecraft

1. Install the HannibalAI JAR and GeckoLib 4.8.6 in the Forge 1.20.1 `mods` folder.
2. Launch Minecraft with Forge 47.4.29.
3. Open the Spawn Eggs creative tab and select **Hannibal Spawn Egg**.
4. Alternatively, use:

```mcfunction
/summon hannibalai:hannibal
```

5. Right-click Hannibal to see his greeting.

## Runtime dependency

GeckoLib 4.8.6 is a required mod dependency. Players need the matching Forge build of GeckoLib installed alongside HannibalAI.

## Project direction

Planned next stages include more detailed facial expressions, conversation-specific poses, independent appearances near the player, home visits, per-player/per-world memory and relationship tracking, private dialogue, the therapy dimension, dinners and study scenes, and the Wendigo form.
