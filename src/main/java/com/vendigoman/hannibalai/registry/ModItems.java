package com.vendigoman.hannibalai.registry;

import com.vendigoman.hannibalai.HannibalAI;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Items added by HannibalAI.
 */
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HannibalAI.MOD_ID);

    public static final RegistryObject<Item> HANNIBAL_SPAWN_EGG =
            ITEMS.register("hannibal_spawn_egg", () -> new ForgeSpawnEggItem(
                    ModEntities.HANNIBAL,
                    0x29272C,
                    0x76253B,
                    new Item.Properties().tab(CreativeModeTab.TAB_SPAWN_EGGS)
            ));

    private ModItems() {
    }
}
