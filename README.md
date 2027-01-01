# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Main package: `com.vendigoman.hannibalai`

## Current status

**Stage 2 — first in-game Hannibal entity.**

The current test implementation includes:
- Registered peaceful Hannibal entity (`hannibalai:hannibal`).
- Spawn egg in the vanilla Spawn Eggs creative tab.
- Temporary humanoid renderer and a 64x64 test texture.
- Basic wandering, looking at nearby players, and looking around.
- A greeting when the player interacts with Hannibal.
- Persistent entity behaviour so he does not despawn when the player moves away.
- English and Russian display names.

The current renderer uses Minecraft's temporary humanoid model. The detailed GeckoLib model and authored animation set are planned for a later stage.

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

5. Right-click Hannibal to see his first greeting.

## Runtime dependency

GeckoLib 4.8.6 is a required mod dependency. Players need the matching Forge build of GeckoLib installed alongside HannibalAI.

## Project direction

Planned next stages include detailed GeckoLib models and animations, independent appearances near the player, home visits, per-player/per-world memory and relationship tracking, private dialogue, the therapy dimension, dinners and study scenes, and the Wendigo form.
