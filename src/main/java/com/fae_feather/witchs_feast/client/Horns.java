package com.fae_feather.witchs_feast.client;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

public class Horns extends BipedEntityModel<LivingEntity> {
  public static final EntityModelLayer LAYER_LOCATION =
      new EntityModelLayer(new Identifier(WitchsFeast.MOD_ID, "horns"), "main");

  public Horns(ModelPart root) {
    super(root);
  }

  public static TexturedModelData getTexturedModelData() {
    // Starts with standard BipedEntityModel parts (head, hat, body, right_arm, left_arm, right_leg, left_leg)
    ModelData modelData = BipedEntityModel.getModelData(Dilation.NONE, 0.0F);
    ModelPartData root = modelData.getRoot();
    ModelPartData head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

    ModelPartData armorHead = head.addChild("armorHead", ModelPartBuilder.create()
            .uv(12, 4).cuboid(-3.7F, -9.5F, -3.4F, 1.5F, 1.5F, 1.5F, new Dilation(0.0F))
            .uv(12, 4).cuboid(2.2F, -9.5F, -3.4F, 1.5F, 1.5F, 1.5F, new Dilation(0.0F)),
        ModelTransform.pivot(0.0F, 0.0F, 0.0F));

    armorHead.addChild("cube_r1", ModelPartBuilder.create()
            .uv(21, 10).cuboid(0.1F, -0.8F, -1.1F, 0.5F, 1.2F, 0.7F, new Dilation(0.0F))
            .uv(21, 10).cuboid(-5.8F, -0.8F, -1.1F, 0.5F, 1.2F, 0.7F, new Dilation(0.0F)),
        ModelTransform.of(2.7F, -11.6F, 2.2F, -1.5708F, 0.0F, 0.0F));

    armorHead.addChild("cube_r2", ModelPartBuilder.create()
            .uv(19, 9).cuboid(-0.1F, -1.5F, -1.2F, 1.0F, 1.9F, 0.8F, new Dilation(0.0F))
            .uv(19, 9).cuboid(-6.0F, -1.5F, -1.2F, 1.0F, 1.9F, 0.8F, new Dilation(0.0F)),
        ModelTransform.of(2.7F, -11.6F, 0.3F, -1.5708F, 0.0F, 0.0F));

    armorHead.addChild("cube_r3", ModelPartBuilder.create()
            .uv(18, 8).cuboid(-0.1F, -1.5F, -0.8F, 1.0F, 1.9F, 1.0F, new Dilation(0.0F))
            .uv(18, 8).cuboid(-6.0F, -1.5F, -0.8F, 1.0F, 1.9F, 1.0F, new Dilation(0.0F)),
        ModelTransform.of(2.7F, -11.6F, -1.0F, -1.1781F, 0.0F, 0.0F));

    armorHead.addChild("cube_r4", ModelPartBuilder.create()
            .uv(15, 6).cuboid(-0.4F, -1.5F, -0.9F, 1.3F, 1.9F, 1.2F, new Dilation(0.0F))
            .uv(15, 6).cuboid(-6.3F, -1.5F, -0.9F, 1.3F, 1.9F, 1.2F, new Dilation(0.0F)),
        ModelTransform.of(2.7F, -10.6F, -2.0F, -0.6981F, 0.0F, 0.0F));

    armorHead.addChild("cube_r5", ModelPartBuilder.create()
            .uv(12, 4).cuboid(-0.5F, -1.5F, -1.0F, 1.5F, 1.5F, 1.5F, new Dilation(0.0F))
            .uv(12, 4).cuboid(-6.4F, -1.5F, -1.0F, 1.5F, 1.5F, 1.5F, new Dilation(0.0F)),
        ModelTransform.of(2.7F, -9.2F, -2.4F, -0.2618F, 0.0F, 0.0F));

    return TexturedModelData.of(modelData, 64, 64);
  }
}