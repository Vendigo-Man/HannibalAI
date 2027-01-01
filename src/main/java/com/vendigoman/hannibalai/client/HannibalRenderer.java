package com.vendigoman.hannibalai.client;

import com.vendigoman.hannibalai.HannibalAI;
import com.vendigoman.hannibalai.entity.HannibalEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Client renderer for the temporary Hannibal model.
 */
public class HannibalRenderer extends MobRenderer<HannibalEntity, HannibalModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(HannibalAI.MOD_ID, "textures/entity/hannibal.png");

    public HannibalRenderer(EntityRendererProvider.Context context) {
        super(context, new HannibalModel(context.bakeLayer(ModelLayers.PLAYER)), 0.35F);
    }

    @Override
    public ResourceLocation getTextureLocation(HannibalEntity entity) {
        return TEXTURE;
    }
}
