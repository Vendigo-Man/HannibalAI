package com.vendigoman.hannibalai;

import com.mojang.logging.LogUtils;
import com.vendigoman.hannibalai.command.HannibalCommands;
import com.vendigoman.hannibalai.registry.ModEntities;
import com.vendigoman.hannibalai.registry.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

/**
 * Main entry point for HannibalAI.
 */
@Mod(HannibalAI.MOD_ID)
public final class HannibalAI {
    public static final String MOD_ID = "hannibalai";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HannibalAI() {
        GeckoLib.initialize();

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(ModItems::addCreative);
        modEventBus.addListener(ModEntities::registerAttributes);

        MinecraftForge.EVENT_BUS.addListener(HannibalCommands::register);

        LOGGER.info("HannibalAI loaded. Per-world player memory and private dialogue enabled.");
    }
}
