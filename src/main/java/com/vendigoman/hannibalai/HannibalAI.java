package com.vendigoman.hannibalai;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

/**
 * Main entry point for the HannibalAI Forge mod.
 *
 * Stage 1 intentionally contains only mod bootstrap and dependency
 * initialization. Entity registration and gameplay systems will be added
 * in later stages.
 */
@Mod(HannibalAI.MOD_ID)
public final class HannibalAI {
    public static final String MOD_ID = "hannibalai";

    private static final Logger LOGGER = LogUtils.getLogger();

    public HannibalAI() {
        GeckoLib.initialize();
        LOGGER.info("HannibalAI loaded (Minecraft 1.20.1 / Forge 47.4.29 / GeckoLib 4.8.6).");
    }
}
