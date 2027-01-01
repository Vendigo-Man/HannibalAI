package com.vendigoman.hannibalai.registry;

import com.vendigoman.hannibalai.HannibalAI;
import com.vendigoman.hannibalai.entity.HannibalEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Deferred entity registrations for HannibalAI.
 */
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HannibalAI.MOD_ID);

    public static final RegistryObject<EntityType<HannibalEntity>> HANNIBAL =
            ENTITY_TYPES.register("hannibal", () -> EntityType.Builder
                    .of(HannibalEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build("hannibal"));

    private ModEntities() {
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(HANNIBAL.get(), HannibalEntity.createAttributes().build());
    }
}
