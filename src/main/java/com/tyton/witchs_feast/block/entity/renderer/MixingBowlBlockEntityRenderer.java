package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.entity.MixingBowlBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class MixingBowlBlockEntityRenderer implements BlockEntityRenderer<MixingBowlBlockEntity> {
  private static final float WHISK_PERIOD = 24f;   // ticks for one full turn
  private static ItemStack whisk;                  // created once, not every frame

  private final ItemRenderer itemRenderer;

  public MixingBowlBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
  }

  @Override
  public void render(MixingBowlBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);
    long seed = entity.getPos().asLong();

    ItemStack outputStack = entity.getStack(9);
    if (!outputStack.isEmpty()) {
      renderItem(outputStack, 0f, 0.2f, 0f, facing, matrices, vertexConsumers, world, seed, light, overlay);
    } else {
      for (int i = 0; i < 9; i++) {
        ItemStack stack = entity.getStack(i);
        if (stack.isEmpty()) continue;
        renderItem(stack, scatter(seed, i, 0), 0.2f, scatter(seed, i, 1),
            facing, matrices, vertexConsumers, world, seed, light, overlay);
      }
    }

    renderWhisk(entity, tickDelta, matrices, vertexConsumers, world, facing, light, overlay);
  }

  private void renderWhisk(MixingBowlBlockEntity entity, float tickDelta, MatrixStack matrices,
                           VertexConsumerProvider vertexConsumers, World world, Direction facing,
                           int light, int overlay) {
    matrices.push();
    matrices.translate(0.5f, 0.3125f, 0.5f);
    applyRotation(matrices, facing);

    if (entity.isWorking()) {
      // Driven by world time, not by the block entity's progress, which isn't sent every tick
      float time = world.getTime() + tickDelta;
      float spinAngle = (time % WHISK_PERIOD) / WHISK_PERIOD * 360f;
      float wobble = (float) Math.sin(time * 0.15f) * 5f;

      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(spinAngle));
      matrices.translate(0.15f, 0, 0);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25f + wobble));
    } else {
      matrices.translate(0.15f, -0.05f, 0);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(55f));
    }

    matrices.translate(-0.1f, 0.25f, -0.1f);
    if (whisk == null) whisk = new ItemStack(ModItems.WHISK);
    itemRenderer.renderItem(whisk, ModelTransformationMode.FIXED, light, overlay, matrices,
        vertexConsumers, world, (int) entity.getPos().asLong());

    matrices.pop();
  }

  private void renderItem(ItemStack stack, float xOffset, float y, float zOffset, Direction facing,
                          MatrixStack matrices, VertexConsumerProvider consumers, World world,
                          long seed, int light, int overlay) {
    matrices.push();
    matrices.translate(0.5 + xOffset, y, 0.5 + zOffset);
    applyRotation(matrices, facing);
    matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
    matrices.scale(0.35f, 0.35f, 0.35f);
    itemRenderer.renderItem(stack, ModelTransformationMode.FIXED, light, overlay, matrices, consumers, world,
        (int) seed);
    matrices.pop();
  }

  /**
   * A stable pseudo-random offset in [-0.15, 0.15] for each slot, with no object created per frame.
   */
  private static float scatter(long seed, int slot, int axis) {
    long h = seed * 31L + slot * 1000L + axis * 7919L;
    h ^= (h >>> 33);
    h *= 0xff51afd7ed558ccdL;
    h ^= (h >>> 33);
    h *= 0xc4ceb9fe1a85ec53L;
    h ^= (h >>> 33);
    return (((h >>> 11) & 0xFFFFFFL) / (float) 0x1000000 - 0.5f) * 0.3f;
  }

  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case WEST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      case EAST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      default -> {
      }
    }
  }
}