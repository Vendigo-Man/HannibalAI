# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.3.1`

## Current status

**Stage 4 — per-player memory and first private dialogue choices.**

- Hannibal tracks each player's UUID independently.
- Memories are stored in the save's Overworld SavedData, shared across dimensions but isolated between different Minecraft worlds.
- The memory records meetings, relationship (-50 to +50), declined conversations, and remembered topics.
- During interaction, Hannibal gives a first-meeting introduction or a greeting tailored to that player's previous topic/response.
- Dialogue options (books, music, art, or ending the conversation) are private to the player interacting with Hannibal.
- New interests are remembered; the first time a topic is shared, relationship increases by 2. Repeating the same topic does not farm relationship.
- Use `/hannibalai memory` to view your own saved memory and relationship.
- Data is saved in the world and persists after restarting the game.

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
3. Spawn Hannibal with the spawn egg or `/summon hannibalai:hannibal`.
4. Right-click Hannibal to open a private dialogue.
5. Click one of the chat options: **Книги**, **Музыка**, **Искусство**, or **Предпочту помолчать**.
6. Use `/hannibalai memory` to inspect the memory stored for your player UUID.

Memories are per world: creating a different Minecraft world starts a new Hannibal memory.

## Runtime dependency

GeckoLib 4.8.6 is required alongside HannibalAI.

## Project direction

Next planned systems include independent appearances near the player, home visits, more dialogue branches and remembered answers, the separate therapy dimension, dinners and study scenes, and the Wendigo form.
