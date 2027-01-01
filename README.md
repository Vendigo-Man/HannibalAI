# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.2.8`

## Current status

**Stage 3 — corrected mirrored arm pose.**

- Uses the supplied 64x64 skin with the previous Hannibal face style.
- Head remains directly above the torso; no neck bone or neck cube.
- Classic player proportions: 8x8x8 head, 8x12x4 torso, 4x12x4 arms, 4x12x4 legs.
- Arms are aligned to shoulder height.
- Restored the mirrored left/right idle wrist/arm angle from the earlier working 0.2.4 animation.
- Fixed the walking cycle so both arms swing in opposite directions rather than moving together.
- Retains the corrected sleeve geometry and restrained idle breathing.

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
