package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.entity.CookingPotBlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class CookingPotBlockEntityRenderer implements BlockEntityRenderer<CookingPotBlockEntity> {

  public CookingPotBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

  @Override
  public void render(CookingPotBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    int progress = entity.propertyDelegate.get(0);
    int maxProgress = entity.propertyDelegate.get(1);
    boolean hasOutput = entity.getCachedState().get(com.tyton.witchs_feast.block.custom.CookingPotBlock.HAS_OUTPUT);

    if (progress <= 0 && !hasOutput) return;

    matrices.push();

    float animProgress = 0.0f;
    if (progress > 0) {
      float totalRotations = 3.0f;
      float speed = (float) maxProgress / totalRotations;
      float time = entity.getWorld().getTime() + tickDelta;
      animProgress = (time % speed) / speed;
    } else {
      animProgress = 0.0f;
    }
    float angle = animProgress * (float)Math.PI * 2.0f;
    float radius = 0.15f;
    double x = 0.5 + Math.cos(angle) * radius;
    double z = 0.5 + Math.sin(angle) * radius;

    matrices.push();
    matrices.translate(x, 0.38, z);

    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25f));
    matrices.multiply(RotationAxis.POSITIVE_Y.rotation(-angle));

    net.minecraft.client.MinecraftClient.getInstance().getItemRenderer().renderItem(
        new net.minecraft.item.ItemStack(com.tyton.witchs_feast.item.ModItems.COOKING_SPOON),
        net.minecraft.client.render.model.json.ModelTransformationMode.FIXED,
        light, overlay, matrices, vertexConsumers, entity.getWorld(), 0);
    matrices.pop();

    if (progress > 0 && entity.getWorld().getRandom().nextFloat() < 0.1f) {
      float trailAngle = angle - 0.4f;
      double trailX = 0.5 + Math.cos(trailAngle) * radius;
      double trailZ = 0.5 + Math.sin(trailAngle) * radius;

      entity.getWorld().addParticle(
          net.minecraft.particle.ParticleTypes.WITCH,
          entity.getPos().getX() + trailX,
          entity.getPos().getY() + 0.45,
          entity.getPos().getZ() + trailZ,
          0, 0.01, 0
      );
    }
    matrices.pop();
  }
}
