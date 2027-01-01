package com.vendigoman.hannibalai.client;

import com.vendigoman.hannibalai.entity.HannibalEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

/**
 * GeckoLib renderer for Hannibal's custom animated model.
 */
public class HannibalRenderer extends GeoEntityRenderer<HannibalEntity> {
    public HannibalRenderer(EntityRendererProvider.Context context) {
        super(context, new HannibalModel());
        this.shadowRadius = 0.35F;
    }
}
