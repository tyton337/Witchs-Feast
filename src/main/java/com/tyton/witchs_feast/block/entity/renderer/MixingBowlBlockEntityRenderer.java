package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.entity.MixingBowlBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

import java.util.Random;

public class MixingBowlBlockEntityRenderer implements BlockEntityRenderer<MixingBowlBlockEntity> {
  private static final ItemStack WHISK = new ItemStack(ModItems.WHISK);

  public MixingBowlBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

  @Override
  public void render(MixingBowlBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    World world = entity.getWorld();
    if (world == null || !world.isClient()) return;

    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);
    int progress = entity.progress;

    ItemStack outputStack = entity.getStack(9);
    if (!outputStack.isEmpty()) {
      renderItem(outputStack, 0f, 0.2f, 0f, facing, matrices, vertexConsumers, world, entity, light, overlay);
    } else {
      for (int i = 0; i < 9; i++) {
        Random rand = new Random(i * 1000L + entity.getPos().asLong());
        float xOffset = (rand.nextFloat() - 0.5f) * 0.3f;
        float zOffset = (rand.nextFloat() - 0.5f) * 0.3f;
        renderItem(entity.getStack(i), xOffset, 0.2f, zOffset, facing, matrices, vertexConsumers, world, entity, light, overlay);
      }
    }

    renderWhisk(entity, tickDelta, matrices, vertexConsumers, world, facing, progress, light, overlay);
  }

  private void renderWhisk(MixingBowlBlockEntity entity, float tickDelta, MatrixStack matrices,
                           VertexConsumerProvider vertexConsumers, World world, Direction facing,
                           int progress, int light, int overlay) {
    matrices.push();
    matrices.translate(0.5f, 0.3125f, 0.5f);
    applyRotation(matrices, facing);

    if (progress > 0) {
      float smoothProgress = progress + tickDelta;
      float spinAngle = (smoothProgress % 24f) / 24f * 360f;
      float wobble = (float) Math.sin(smoothProgress * 0.15f) * 5f;

      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(spinAngle));
      matrices.translate(0.15f, 0, 0);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25f + wobble));

      if (world.random.nextFloat() < 0.05f) {
        world.addParticle(ParticleTypes.WITCH,
            entity.getPos().getX() + 0.5 + (Math.cos(Math.toRadians(spinAngle)) * 0.15),
            entity.getPos().getY() + 0.4,
            entity.getPos().getZ() + 0.5 + (Math.sin(Math.toRadians(spinAngle)) * 0.15),
            0, 0.02, 0);
      }
    } else {
      matrices.translate(0.15f, -0.05f, 0);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(55f));
    }

    matrices.translate(-0.1f, 0.25f, -0.1f);
    MinecraftClient.getInstance().getItemRenderer().renderItem(WHISK,
        ModelTransformationMode.FIXED, light, overlay, matrices, vertexConsumers, world,
        (int) entity.getPos().asLong());

    matrices.pop();
  }

  private void renderItem(ItemStack stack, float xOffset, float y, float zOffset, Direction facing, MatrixStack matrices,
                          VertexConsumerProvider consumers, World world, MixingBowlBlockEntity entity,
                          int light, int overlay) {
    if (!stack.isEmpty()) {
      matrices.push();
      matrices.translate(0.5 + xOffset, y, 0.5 + zOffset);
      applyRotation(matrices, facing);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
      matrices.scale(0.35f, 0.35f, 0.35f);
      MinecraftClient.getInstance().getItemRenderer().renderItem(stack, ModelTransformationMode.FIXED,
          light, overlay, matrices, consumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }
  }

  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case WEST  -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      case EAST  -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      default    -> {}
    }
  }
}