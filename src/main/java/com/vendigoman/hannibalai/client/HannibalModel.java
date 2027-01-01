package com.vendigoman.hannibalai.client;

import com.vendigoman.hannibalai.HannibalAI;
import com.vendigoman.hannibalai.entity.HannibalEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

/**
 * GeckoLib model definition.
 *
 * The defaulted entity model resolves:
 * - geo/entity/hannibal.geo.json
 * - textures/entity/hannibal.png
 * - animations/entity/hannibal.animation.json
 *
 * It also supports automatic look-at rotation for the "head" bone.
 */
public class HannibalModel extends DefaultedEntityGeoModel<HannibalEntity> {
    public HannibalModel() {
        super(new ResourceLocation(HannibalAI.MOD_ID, "hannibal"));
    }
}
