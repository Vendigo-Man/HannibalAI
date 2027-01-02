# HannibalAI

A Minecraft Forge mod for Minecraft 1.20.1, inspired by NBC's *Hannibal*.

## Development target

- Minecraft: 1.20.1
- Minecraft Forge: 47.4.29
- Java: 17
- GeckoLib: 4.8.6
- Mod ID: `hannibalai`
- Mod version: `0.3.2`

## Current status

**Stage 4 — per-player memory, one-at-a-time dialogue, and a stationary Hannibal.**

- Hannibal tracks each player's UUID independently.
- Memories are stored in the save's Overworld SavedData, shared between dimensions but isolated between different Minecraft worlds.
- The memory records meetings, relationship (-50 to +50), declined conversations, remembered topics, and whether a dialogue is awaiting an answer.
- Each player can have only one unfinished conversation at a time.
- Interacting again before answering does not start a new meeting: Hannibal reminds the player that the previous topic is unfinished and repeats the answer choices.
- Clicking an answer completes the pending conversation. A fresh topic can begin only after the next interaction.
- Old or repeated chat options do not open a new conversation after the current one is completed.
- The reply is private to the player who selected it and remains available even if they step away from Hannibal.
- Removed random wandering. Hannibal stays in place, looks at nearby players, and does not stroll away during conversations.
- Use `/hannibalai memory` to view your own saved memory and relationship.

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
4. Right-click Hannibal. The first interaction opens a dialogue and shows clickable answers.
5. Right-click him again without answering: he reminds you that the previous topic is unfinished and repeats the same choices.
6. Click one answer to finish that conversation. The next interaction can start a new one.
7. Use `/hannibalai memory` to inspect the memory stored for your player UUID.

Memories and pending conversations are saved per world and per player.

## Runtime dependency

GeckoLib 4.8.6 is required alongside HannibalAI.

## Project direction

Next planned systems include more dialogue branches and remembered answers, independent appearances near the player, home visits, the separate therapy dimension, dinners and study scenes, and the Wendigo form.
