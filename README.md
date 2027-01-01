# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.3`

## Current status

**Stage 3 — reference-skin model with vanilla player proportions.**

This release uses the uploaded reference skin as the source for its 64x64 UV texture:
- Chestnut side-swept hair, pale face, and dark burgundy eyes.
- Midnight-navy suit, white collar and cuffs, burgundy tie, and red lapel flower.
- Standard classic player proportions: 8x8x8 head, 8x12x4 torso, 4x12x4 arms, and 4x12x4 legs.
- Head is attached directly to the torso. There is no separate neck bone or neck cube.
- Standard Minecraft limb layout: no oversized or protruding foot cubes.
- GeckoLib idle breathing, walking, and head tracking.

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
