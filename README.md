# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.6`

## Current status

**Stage 3 — hairstyle refinement and revised arm pose.**

- The original supplied 64x64 skin and previous Hannibal face style are retained.
- Added a small swept front fringe using the hair pixels in the supplied skin's UV layout.
- Head remains directly attached above the torso; there is no neck bone or neck cube.
- Classic player proportions remain for head and torso.
- Arms are elongated by 12% through GeckoLib scale tracks and held slightly outward in a raised resting pose.
- Walking keeps the arms lifted and animates their swing.
- GeckoLib idle breathing, walking, and head tracking remain enabled.

## Requirements

- Java 17
- Minecraft 1.20.1
- Minecraft Forge 47.4.29
- GeckoLib Forge 1.20.1 version 4.8.6

## Build

Windows:

```powershell
.\gradlew.bat build
```

macOS/Linux:

```bash
./gradlew build
```

The distributable JAR is created in `build/libs/`.

## Test in Minecraft

1. Install the HannibalAI JAR and GeckoLib 4.8.6 in the Forge 1.20.1 `mods` folder.
2. Launch Minecraft with Forge 47.4.29.
3. Use the Hannibal Spawn Egg or run:

```mcfunction
/summon hannibalai:hannibal
```

4. Right-click Hannibal to see his greeting.

## Runtime dependency

GeckoLib 4.8.6 is required alongside HannibalAI.

## Project direction

Planned next stages include independent appearances near the player, home visits, per-player/per-world memory and relationship tracking, private dialogue, the therapy dimension, dinners and study scenes, and the Wendigo form.
