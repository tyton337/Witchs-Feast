package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.entity.CookingRangeBlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

public class CookingRangeBlockEntityRenderer implements BlockEntityRenderer<CookingRangeBlockEntity> {
  public CookingRangeBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

  @Override
  public void render(CookingRangeBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
  }

  /**
   * Rotates the rendering to match the block's orientation
   */
  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case NORTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(0));
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case WEST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      case EAST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      default -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(0));
    }
  }
}