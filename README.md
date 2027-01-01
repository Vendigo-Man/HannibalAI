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

**Stage 1 — project foundation.** This version sets up the ForgeGradle workspace, mod metadata, GeckoLib dependency, and a minimal mod entry point. It does not yet include Hannibal's entity, models, animations, dialogue, memory, or gameplay systems.

## Requirements

- 64-bit JDK 17
- Internet connection for Gradle to download Minecraft, Forge, and GeckoLib dependencies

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

## Runtime dependency

GeckoLib 4.8.6 is declared as a required mod dependency. Players need the matching Forge build of GeckoLib installed alongside HannibalAI.

## Project direction

The planned implementation will be developed in stages: entity registration and model, appearance and approach behaviour, per-player/per-world memory and relationship tracking, private dialogue, the therapy dimension, dinners and study scenes, and the Wendigo form.
