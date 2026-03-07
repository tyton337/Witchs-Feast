package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.entity.CuttingBoardBlockEntity;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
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

public class CuttingBoardBlockEntityRenderer implements BlockEntityRenderer<CuttingBoardBlockEntity> {

  public CuttingBoardBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    // Constructor can stay empty or be used for text renderers
  }

  @Override
  public void render(CuttingBoardBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
    World world = entity.getWorld();
    if (world == null) return;

    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);

    ItemStack inputStack = entity.getStack(0);
    ItemStack knifeStack = entity.getStack(1);
    ItemStack outputStack = entity.getStack(2);
    boolean isCrafting = entity.getPropertyDelegate().get(0) > 0 && !inputStack.isEmpty();

    // 1. ALWAYS Render Input (Slot 0) - Position: LEFT
    if (!inputStack.isEmpty()) {
      matrices.push();
      matrices.translate(0.5f, 0.1f, 0.5f);
      applyRotation(matrices, facing);
      matrices.translate(-0.25f, 0, 0); // Offset to the left
      matrices.scale(0.3f, 0.3f, 0.3f);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(270));
      itemRenderer.renderItem(inputStack, ModelTransformationMode.FIXED, light,
          OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }

    // 2. ALWAYS Render Output (Slot 2) - Position: RIGHT
    if (!outputStack.isEmpty()) {
      matrices.push();
      matrices.translate(0.5f, 0.1f, 0.5f);
      applyRotation(matrices, facing);
      matrices.translate(0.25f, 0, 0); // Offset to the right
      matrices.scale(0.3f, 0.3f, 0.3f);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(270));
      itemRenderer.renderItem(outputStack, ModelTransformationMode.FIXED, light,
          OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }

    // 3. Render Knife (Slot 1) - Position: CENTER
    if (!knifeStack.isEmpty()) {
      matrices.push();

      // Determine if we should center the knife
      // Logic: If not crafting AND an output exists, use 0 offset. Otherwise, use input offset (-0.25f).
      boolean shouldCenter = !isCrafting && !outputStack.isEmpty();
      float horizontalOffset = shouldCenter ? 0.0f : -0.25f;

      float baseY = isCrafting ? 0.25f : 0.1f;
      float chopHeight = 0.0f;
      float tiltAngle = 0.0f;

      if (isCrafting) {
        float time = (world.getTime() + tickDelta) * 0.4f;
        chopHeight = Math.abs((float) Math.sin(time)) * 0.2f;
        tiltAngle = (float) Math.sin(time) * 5f;
      }

      matrices.translate(0.5f, baseY + chopHeight, 0.5f);
      applyRotation(matrices, facing);

      // Apply the dynamic offset (Center vs Left)
      matrices.translate(horizontalOffset, 0, 0);

      matrices.scale(0.45f, 0.45f, 0.45f);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90 + tiltAngle));

      if (isCrafting) {
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(45));
      } else {
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90));
      }

      itemRenderer.renderItem(knifeStack, ModelTransformationMode.FIXED, light,
          OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }
  }

  /**
   * Helper to rotate the MatrixStack based on the block's Direction
   */
  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case NORTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(0));
      case WEST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      case EAST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      default -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(0));
    }
  }
}