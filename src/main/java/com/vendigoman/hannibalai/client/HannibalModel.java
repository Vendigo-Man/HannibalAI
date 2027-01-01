package com.vendigoman.hannibalai.client;

import com.vendigoman.hannibalai.entity.HannibalEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Pose;
import net.minecraft.client.model.geom.ModelPart;

/**
 * Temporary humanoid model. It uses Minecraft's standard biped animation
 * setup so walking and head tracking work while the detailed GeckoLib
 * model is being developed.
 */
public class HannibalModel extends HumanoidModel<HannibalEntity> {
    public HannibalModel(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(HannibalEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
