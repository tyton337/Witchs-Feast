package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.entity.MortarBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class MortarBlockEntityRenderer implements BlockEntityRenderer<MortarBlockEntity> {
  public MortarBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

  @Override
  public void render(MortarBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    World world = entity.getWorld();
    if (world == null) return;

    // 1. Get the direction from the block state
    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);
    ItemStack inputStack = entity.getStack(0);
    ItemStack outputStack = entity.getStack(1);
    int progress = entity.getPropertyDelegate().get(0);

    // --- RENDER INPUT ---
    if (!inputStack.isEmpty()) {
      matrices.push();
      matrices.translate(0.5, 0.22, 0.5);
      applyRotation(matrices, facing);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
      matrices.scale(0.35f, 0.35f, 0.35f);
      MinecraftClient.getInstance().getItemRenderer().renderItem(inputStack,
          ModelTransformationMode.FIXED, light, overlay, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }

    // --- RENDER OUTPUT ---
    if (!outputStack.isEmpty()) {
      matrices.push();
      matrices.translate(0.5, 0.12, 0.5);
      applyRotation(matrices, facing);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
      matrices.scale(0.35f, 0.35f, 0.35f);
      MinecraftClient.getInstance().getItemRenderer().renderItem(outputStack,
          ModelTransformationMode.FIXED, light, overlay, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
      matrices.pop();
    }

    // --- RENDER PESTLE ---
    matrices.push(); // Always push for the pestle

    if (progress > 0) {
      // --- CASE: CRAFTING (Spinning & Leaning) ---
      matrices.translate(0.5f, 0.3125f, 0.5f);
      applyRotation(matrices, facing);

      float smoothProgress = (float)progress + tickDelta;
      float angle = (smoothProgress / 72f) * 360f * 4f;
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));

      // Apply the lean
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(30f));
      matrices.translate(-0.1f, 0.5f, -0.1f);
    } else {
      // --- CASE: IDLE (Leaning but Motionless) ---
      // We use the same height as the spinning version so it doesn't "jump"
      matrices.translate(0.5f, 0.3125f, 0.5f);
      applyRotation(matrices, facing);

      // We apply the lean (30 degrees) but NO Y-axis spin
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(30f));

      // Pivot fix to keep the tip pinned to the center
      matrices.translate(-0.1f, 0.5f, -0.1f);
    }

    ItemStack pestleStack = getItemStack(entity);
    MinecraftClient.getInstance().getItemRenderer().renderItem(pestleStack,
        ModelTransformationMode.FIXED, light, overlay, matrices, vertexConsumers, world, (int) entity.getPos().asLong());

    matrices.pop(); // Always pop for the pestle
  }

  private static @NotNull ItemStack getItemStack(MortarBlockEntity entity) {
    Block block = entity.getCachedState().getBlock();
    ItemStack pestleStack;
    if (block == ModBlocks.ANDESITE_MORTAR) {
      pestleStack = new ItemStack(ModItems.ANDESITE_PESTLE);
    } else if (block == ModBlocks.BASALT_MORTAR) {
      pestleStack = new ItemStack(ModItems.BASALT_PESTLE);
    } else if (block == ModBlocks.BLACKSTONE_MORTAR) {
      pestleStack = new ItemStack(ModItems.BLACKSTONE_PESTLE);
    }else if (block == ModBlocks.DARK_PRISMARINE_MORTAR) {
      pestleStack = new ItemStack(ModItems.DARK_PRISMARINE_PESTLE);
    }else if (block == ModBlocks.DEEPSLATE_MORTAR) {
      pestleStack = new ItemStack(ModItems.DEEPSLATE_PESTLE);
    }else if (block == ModBlocks.DIORITE_MORTAR) {
      pestleStack = new ItemStack(ModItems.DIORITE_PESTLE);
    }else if (block == ModBlocks.ENDSTONE_MORTAR) {
      pestleStack = new ItemStack(ModItems.ENDSTONE_PESTLE);
    }else if (block == ModBlocks.GRANITE_MORTAR) {
      pestleStack = new ItemStack(ModItems.GRANITE_PESTLE);
    }else if (block == ModBlocks.OBSIDIAN_MORTAR) {
      pestleStack = new ItemStack(ModItems.OBSIDIAN_PESTLE);
    }else if (block == ModBlocks.PRISMARINE_MORTAR) {
      pestleStack = new ItemStack(ModItems.PRISMARINE_PESTLE);
    }else if (block == ModBlocks.QUARTZ_MORTAR) {
      pestleStack = new ItemStack(ModItems.QUARTZ_PESTLE);
    }else if (block == ModBlocks.STONE_MORTAR) {
      pestleStack = new ItemStack(ModItems.STONE_PESTLE);
    }else if (block == ModBlocks.TUFF_MORTAR) {
      pestleStack = new ItemStack(ModItems.TUFF_PESTLE);
    } else {
      pestleStack = new ItemStack(ModItems.STONE_PESTLE); // Default
    }
    return pestleStack;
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