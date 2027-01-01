# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.4`

## Current status

**Stage 3 — exact supplied Minecraft skin texture and classic player rig.**

This release uses the supplied 64x64 `char.png` skin file directly, including its alpha channel and second-layer details. It is not a manually recoloured approximation.

The geometry uses classic player proportions:
- Head: 8x8x8, with the vanilla head overlay.
- Torso: 8x12x4.
- Arms: 4x12x4.
- Legs: 4x12x4.
- Head attaches directly to the torso line; there is no separate neck bone or neck cube.
- Separate vanilla-style outer layers allow skin hair, sleeves, jacket, and trouser details to show.

GeckoLib idle breathing, walking, and head tracking remain enabled.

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
