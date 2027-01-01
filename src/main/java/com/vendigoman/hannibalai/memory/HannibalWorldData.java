package com.vendigoman.hannibalai.memory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * World-scoped storage for Hannibal's separate memories of every player.
 *
 * The data is attached to the Overworld so it is shared between dimensions,
 * but each Minecraft save gets its own independent file.
 */
public final class HannibalWorldData extends SavedData {
    private static final String DATA_NAME = "hannibalai_player_memory";
    private static final String PLAYERS_TAG = "Players";

    private final Map<UUID, PlayerMemory> players = new HashMap<>();

    public static HannibalWorldData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                HannibalWorldData::load,
                HannibalWorldData::new,
                DATA_NAME
        );
    }

    public PlayerMemory getOrCreate(UUID playerId) {
        return players.computeIfAbsent(playerId, ignored -> new PlayerMemory());
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        CompoundTag playersTag = new CompoundTag();
        for (Map.Entry<UUID, PlayerMemory> entry : players.entrySet()) {
            playersTag.put(entry.getKey().toString(), entry.getValue().save());
        }
        tag.put(PLAYERS_TAG, playersTag);
        return tag;
    }

    public static HannibalWorldData load(CompoundTag tag) {
        HannibalWorldData data = new HannibalWorldData();
        CompoundTag playersTag = tag.getCompound(PLAYERS_TAG);

        for (String key : playersTag.getAllKeys()) {
            try {
                UUID playerId = UUID.fromString(key);
                data.players.put(playerId, PlayerMemory.load(playersTag.getCompound(key)));
            } catch (IllegalArgumentException ignored) {
                // Ignore malformed UUID entries instead of preventing world load.
            }
        }

        return data;
    }
}
