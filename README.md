# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.2`
- Main package: `com.vendigoman.hannibalai`

## Current status

**Stage 3 — reference-skin-inspired model revision.**

This release revises Hannibal's proportions toward the supplied Minecraft skin:
- Symmetrical classic player proportions: 8x8 head, 8x12 torso, 4x12 arms and legs.
- Warm pale face, chestnut side-swept hair, and large burgundy-dark eyes.
- Midnight-navy suit, ivory collar and cuffs, burgundy tie, and a red lapel flower.
- Standard 64x64 UV atlas layout.
- GeckoLib idle breathing and a restrained walking cycle.

The model remains a first custom pass. Fine facial details, richer hair silhouette, sitting/reading poses, and the Wendigo model are planned for later stages.

## Requirements

- 64-bit JDK 17 for development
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

4. Right-click Hannibal to hear his greeting.

## Runtime dependency

GeckoLib 4.8.6 is required alongside HannibalAI.

## Project direction

Planned next stages include independent appearances near the player, home visits, per-player/per-world memory and relationship tracking, private dialogue, the therapy dimension, dinners and study scenes, and the Wendigo form.
