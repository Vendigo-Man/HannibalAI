package com.vendigoman.hannibalai.client;

import com.vendigoman.hannibalai.HannibalAI;
import com.vendigoman.hannibalai.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-only renderer registration.
 */
@Mod.EventBusSubscriber(modid = HannibalAI.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.HANNIBAL.get(), HannibalRenderer::new);
    }
}
